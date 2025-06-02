package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.diary.code.DiaryErrorStatus;
import nilo.gridam.domain.diary.code.EmotionCardErrorStatus;
import nilo.gridam.domain.diary.converter.DiaryConverter;
import nilo.gridam.domain.diary.converter.EmotionCardConverter;
import nilo.gridam.domain.diary.converter.HashtagConverter;
import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.diary.entity.Hashtag;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import nilo.gridam.domain.diary.repository.EmotionCardRepository;
import nilo.gridam.domain.diary.repository.HashtagRepository;
import nilo.gridam.domain.image.entity.ImageFile;
import nilo.gridam.domain.image.repository.ImageFileRepository;
import nilo.gridam.domain.image.service.ImageService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.diary.converter.EmotionStatConverter;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.config.FastApiConfig;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class DiaryServiceImpl implements DiaryService {

    private final DiaryRepository diaryRepository;
    private final UserRepository userRepository;
    private final EmotionCardRepository emotionCardRepository;
    private final HashtagRepository hashtagRepository;
    private final ImageService imageService;
    private final FastApiConfig fastApiConfig;
    private final EmotionStatService emotionStatService;

    @Value("${cloud.kakao.object-storage.path.diary}")
    private String diaryImagePath;

    @Override
    @Transactional
    public DiaryResponseDto.WriteDiary writeDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image) throws IOException {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Diary newDiary = saveDiary(request, user, image);

        return DiaryConverter.toWriteDiaryDto(newDiary);
    }

    @Override
    @Transactional
    public DiaryResponseDto.WriteDiary rewriteDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image, UUID diaryId) throws IOException {
        // 기존 일기/카드/해시태그 삭제 후 새로 생성
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 기존 Diary 조회 및 삭제
        Diary existingDiary = diaryRepository.findById(diaryId).
                orElseThrow(() -> new RestApiException(DiaryErrorStatus.DIARY_NOT_FOUND));

        if(existingDiary.getImageUrl() != null){
            imageService.deleteImageByUrl(existingDiary.getImageUrl()); // 일기 이미지 삭제
        }

        imageService.deleteImageByUrl(existingDiary.getEmotionCard().getCardImageUrl()); // 감정 카드 이미지 삭제

        diaryRepository.delete(existingDiary); // Cascade로 연관 엔티티도 삭제됨

        Diary newDiary = saveDiary(request, user, image);

        return DiaryConverter.toWriteDiaryDto(newDiary);
    }

    private Diary saveDiary(DiaryRequestDto.CreateDiary request, User user, MultipartFile image) throws IOException {

        Diary diary = DiaryConverter.toDiary(request, user);

        if (image != null) {
            String diaryImageUrl = imageService.uploadImage(image, diaryImagePath);
            diary.setImageUrl(diaryImageUrl);
        }

        return diaryRepository.save(diary);
    }

    @Override
    @Transactional
    public void generateCard(Diary diary) {
        DiaryRequestDto.CreateDiary request = DiaryConverter.toCreateDiaryRequestDto(diary);
        UUID userId = diary.getUser().getId();

        // 감정 분석
        DiaryResponseDto.EmotionAnalysis emotionAnalysis = emotionAnalysis(request);

        // 감정 통계 저장
        emotionStatService.save(userId, EmotionStatConverter.toEmotionStatRequestDto(emotionAnalysis, diary.getCreatedAt()));

        // 감정 키워드 기반 이미지
        ImageFile originalImage = imageService.getRandomImageByKeyword(emotionAnalysis.getKeyword());
        String originalImageUrl = originalImage.getUrl();

        // 오버레이 요청
        DiaryRequestDto.OverlayRequest overlayRequest = DiaryConverter.toDiaryOverlayRequestDTO(originalImageUrl, emotionAnalysis);
        String emotionCardImageUrl = overlay(overlayRequest);

        // 감정 카드 생성 및 저장
        EmotionCard emotionCard = EmotionCardConverter.toEmotionCard(diary, emotionAnalysis, originalImage, emotionCardImageUrl);
        emotionCardRepository.save(emotionCard);

        // 해시태그 저장
        for (String hashtag : emotionAnalysis.getHashtags()) {
            Hashtag newHashtag = HashtagConverter.toHashtag(emotionCard, hashtag);
            hashtagRepository.save(newHashtag);
        }
    }

    private DiaryResponseDto.EmotionAnalysis emotionAnalysis(DiaryRequestDto.CreateDiary request) {
        String fastApiEndpoint = fastApiConfig.getEndpoint()+"/emotion_analysis";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<DiaryRequestDto.CreateDiary> requestEntity = new HttpEntity<>(request, headers);

        ResponseEntity<DiaryResponseDto.EmotionAnalysis> exchange = restTemplate.exchange(fastApiEndpoint, HttpMethod.POST, requestEntity, DiaryResponseDto.EmotionAnalysis.class);

        if (exchange.getStatusCode() == HttpStatus.OK) {
            return exchange.getBody();
        } else {
            throw new RestApiException(DiaryErrorStatus.AI_ANALYSIS_FAILED);
        }
    }

    private String overlay(DiaryRequestDto.OverlayRequest request) {
        String fastApiEndpoint = fastApiConfig.getEndpoint() + "/overlay";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<DiaryRequestDto.OverlayRequest> requestEntity = new HttpEntity<>(request, headers);

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    fastApiEndpoint,
                    HttpMethod.POST,
                    requestEntity,
                    Map.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                return (String) response.getBody().get("imageUrl");
            } else {
                throw new RestApiException(EmotionCardErrorStatus.OVERLAY_FAILED);
            }
        } catch (HttpClientErrorException e) {
            // 400 에러 처리 (잘못된 요청)
            log.error("오버레이 API 호출 실패 (400): {}", e.getMessage());
            throw new RestApiException(EmotionCardErrorStatus.OVERLAY_FAILED);
        } catch (HttpServerErrorException e) {
            // 500 에러 처리 (서버 에러)
            log.error("오버레이 API 호출 실패 (500): {}", e.getMessage());
            throw new RestApiException(EmotionCardErrorStatus.OVERLAY_FAILED);
        } catch (Exception e) {
            // 기타 예외 처리
            log.error("오버레이 API 호출 중 예외 발생: {}", e.getMessage());
            throw new RestApiException(EmotionCardErrorStatus.OVERLAY_FAILED);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public DiaryResponseDto.GetDiary getDiary(UUID userId, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Diary diary = diaryRepository.findByUserAndCreatedAtBetween(user, startOfDay, endOfDay)
                .orElseThrow(() -> new RestApiException(DiaryErrorStatus.DIARY_NOT_FOUND));

        return DiaryConverter.toGetDiaryDto(diary);
    }


    @Override
    @Transactional(readOnly = true)
    public List<DiaryResponseDto.GetDiaryListItem> getDiaryList(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        List<Diary> diaries = diaryRepository.findAllByUserOrderByCreatedAtDesc(user);

        if (diaries.isEmpty())
            return null;

        return diaries.stream()
                .map(DiaryConverter::toGetDiaryListItemDto)
                .toList();
    }

    @Override
    @Transactional
    public String deleteDiary(UUID diaryId, UUID userId) {

        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(DiaryErrorStatus.DIARY_NOT_FOUND));

        if (!diary.getUser().getId().equals(userId)) {
            throw new RestApiException(DiaryErrorStatus.UNAUTHORIZED_DIARY);
        }

        if(diary.getImageUrl() != null){
            imageService.deleteImageByUrl(diary.getImageUrl()); // 일기 이미지 삭제
        }

        imageService.deleteImageByUrl(diary.getEmotionCard().getCardImageUrl()); // 감정 카드 이미지 삭제

        diaryRepository.delete(diary); // 일기 삭제

        return "일기가 정상적으로 삭제되었습니다.";
    }
}
