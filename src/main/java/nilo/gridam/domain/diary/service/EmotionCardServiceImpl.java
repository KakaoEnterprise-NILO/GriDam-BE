package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.code.EmotionCardErrorStatus;
import nilo.gridam.domain.diary.converter.EmotionCardConverter;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.repository.EmotionCardRepository;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.entity.EmotionStat;
import nilo.gridam.domain.user.repository.EmotionStatRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class EmotionCardServiceImpl implements EmotionCardService {

    private final EmotionCardRepository emotionCardRepository;
    private final EmotionStatRepository emotionStatRepository;

    @Override
    @Transactional
    public EmotionCardResponseDto.getEmotionCard getEmotionCard(LocalDate date) {
        // createdAt이 해당 날짜인 diary 가져오기
        EmotionCard emotionCard = emotionCardRepository.findAll().stream()
                .filter(card -> card.getDiary().getCreatedAt().toLocalDate().equals(date))
                .findFirst()
                .orElseThrow(() -> new RestApiException(EmotionCardErrorStatus.EMOTION_CARD_NOT_FOUND));

        UUID userId = emotionCard.getDiary().getUser().getId();

        // 세부 감정과 작성 날짜/요일은 MongoDB EmotionStat 에서 가져옴
        EmotionStat emotionStat = emotionStatRepository.findByUserIdAndDate(userId, date)
                .orElseThrow(() -> new RestApiException(EmotionCardErrorStatus.EMOTION_STAT_NOT_FOUND));

        return EmotionCardConverter.toEmotionCardResponseDto(emotionCard, emotionStat);
    }

    @Override
    @Transactional
    public String getEmotionCardImage(Diary diary) {
        // 감정 카드의 이미지 URL을 반환
        UUID diaryId = diary.getId();
        EmotionCard emotionCard = emotionCardRepository.findByDiaryId(diaryId)
                .orElseThrow(() -> new RestApiException(EmotionCardErrorStatus.EMOTION_CARD_NOT_FOUND));
        return emotionCard.getCardImage();
    }
  
    @Transactional(readOnly = true)
    public EmotionCardResponseDto.EmotionCardList getEmotionCardList(UUID userId, Long cursor, int size, boolean isMyCard) {

        // 1. 무한 스크롤 기반 카드 목록 조회
        Slice<EmotionCard> emotionCards = emotionCardRepository.findEmotionCardsByUserId(userId, cursor, size, isMyCard);

        // 2. DTO 변환
        List<EmotionCardResponseDto.EmotionCardList.CardInfo> cardInfoList = EmotionCardConverter.toCardInfoListDto(emotionCards);

        // 3. 다음 커서 계산
        Long nextCursor = emotionCards.hasNext() ? emotionCards.getContent().get(emotionCards.getContent().size() - 1).getId() : null;

        return EmotionCardConverter.toEmotionCardListDto(cardInfoList, nextCursor, emotionCards.hasNext());
    }


    @Transactional(readOnly = true)
    public EmotionCardResponseDto.getEmotionCardImage getEmotionCardImage(Long emotionCardId, UUID currentUserId) {
        EmotionCard emotionCard = emotionCardRepository.findById(emotionCardId)
                .orElseThrow(() -> new RestApiException(EmotionCardErrorStatus.EMOTION_CARD_NOT_FOUND));

        Diary diary = emotionCard.getDiary();
        if (!diary.getUser().getId().equals(currentUserId)) {
            throw new RestApiException(UserErrorStatus.USER_FORBIDDEN);
        }

        return EmotionCardConverter.toEmotionCardImageResponseDto(emotionCard);
    }
}
