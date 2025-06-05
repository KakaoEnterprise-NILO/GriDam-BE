package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public interface EmotionCardService {

    EmotionCardResponseDto.getEmotionCard getEmotionCard(LocalDate date);

    String getEmotionCardImage(UUID diaryId);

    EmotionCardResponseDto.EmotionCardList getEmotionCardList(UUID userId, Long cursor, int size, boolean isMyCard);

    EmotionCardResponseDto.getEmotionCardImage getEmotionCardImage(Long emotionCardId, UUID currentUserId);
}

