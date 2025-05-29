package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.diary.code.DiaryErrorStatus;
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
import nilo.gridam.domain.image.service.ImageService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.EmotionStatConverter;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.domain.user.service.EmotionStatService;
import nilo.gridam.global.auth.config.FastApiConfig;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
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
    public DiaryResponseDto.CreateDiary createDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image) throws IOException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Diary diary = DiaryConverter.toDiary(request, user);

        if (image != null) {
            String diaryImageUrl = imageService.uploadImage(image, diaryImagePath);
            diary.setImageUrl(diaryImageUrl);
        }

        diaryRepository.save(diary);

        // FastApi를 통해 감정 분석 수행
        DiaryResponseDto.EmotionAnalysis emotionAnalysis = emotionAnalysis(request);

        emotionStatService.save(userId, EmotionStatConverter.toEmotionStatRequestDto(emotionAnalysis, diary.getCreatedAt()));

        // 감정 카드 생성 및 저장
        EmotionCard emotionCard = EmotionCardConverter.toEmotionCard(diary, emotionAnalysis);

        // TODO : 추후 이미지 서버에 저장 시, 요약 텍스트와 키워드로 이미지 가져올 수 있도록 구현
        // emotionCard.setCardImage(diary.getImageFile()); // 임시로 일기 이미지 저장

        emotionCardRepository.save(emotionCard);

        for (String hashtag : emotionAnalysis.getHashtags()) {
            Hashtag newHashtag = HashtagConverter.toHashtag(emotionCard, hashtag);
            hashtagRepository.save(newHashtag);
        }

        return DiaryConverter.toCreateDiaryDto(diary, emotionAnalysis);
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
}
