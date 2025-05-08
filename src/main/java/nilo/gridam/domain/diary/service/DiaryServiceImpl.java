package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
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
import nilo.gridam.domain.image.entity.ImageFile;
import nilo.gridam.domain.image.service.ImageService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.config.FastApiConfig;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DiaryServiceImpl implements DiaryService {

    private final DiaryRepository diaryRepository;
    private final UserRepository userRepository;
    private final EmotionCardRepository emotionCardRepository;
    private final HashtagRepository hashtagRepository;
    private final ImageService imageService;
    private final FastApiConfig fastApiConfig;

    @Override
    @Transactional
    public DiaryResponseDto.CreateDiary createDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image) throws IOException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Diary diary = DiaryConverter.toDiary(request, user);

        if (image != null) {
            ImageFile uploadImage = imageService.uploadImage(image);
            diary.setImageFile(uploadImage);
        }

        diaryRepository.save(diary);

        DiaryResponseDto.EmotionAnalysis emotionAnalysis = emotionAnalysis(request);

        EmotionCard emotionCard = EmotionCardConverter.toEmotionCard(diary, emotionAnalysis);

        // TODO : 추후 이미지 서버에 저장 시, 요약 텍스트와 키워드로 이미지 가져올 수 있도록 구현
        emotionCard.setCardImage(diary.getImageFile()); // 임시로 일기 이미지 저장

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
/*
    @Override
    @Transactional
    public void deleteDiary(UUID diaryId) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(DiaryErrorStatus.DIARY_NOT_FOUND));
        diaryRepository.delete(diary);
    }

    @Override
    @Transactional
    public DiaryResponseDto.detailResponse updateDiary(UUID diaryId, DiaryRequestDto.Write request) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(DiaryErrorStatus.DIARY_NOT_FOUND));

        Image image = imageRepository.findById(request.getImageId())
                .orElseThrow(() -> new RestApiException(DiaryErrorStatus.PICTURE_NO_ATTACHED));

        diary.updateDiary(request.getContent(), image);
        Diary updatedDiary = diaryRepository.save(diary);

        image.assignToEntity(updatedDiary.getId().toString(), EntityType.DIARY);
        imageRepository.save(image);

        return DiaryConverter.toDto(updatedDiary);
    }

    @Override
    public DiaryResponseDto.detailResponse getDiary(UUID diaryId) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(DiaryErrorStatus.DIARY_NOT_FOUND));
        return DiaryConverter.toDto(diary);
    }

    @Override
    public DiaryResponseDto.ListResponse getDiaryListByChild(UUID childId, Pageable pageable) {
        if (!childRepository.existsById(childId)) {
            throw new RestApiException(UserErrorStatus.USER_NOT_FOUND);
        }
        Page<Diary> diaryPage = diaryRepository.findByChildUserId(childId, pageable);
        return DiaryConverter.toListResponse(diaryPage);
    }

    @Override
    public List<DiaryResponseDto.detailResponse> getRecentDiaries() {
        List<Diary> diaries = diaryRepository.findTop10OrderByCreatedAtDesc();
        return DiaryConverter.toDtoList(diaries);
    }*/
}
