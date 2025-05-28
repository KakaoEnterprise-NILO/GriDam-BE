package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public interface EmotionCardService {

    EmotionCardResponseDto.getEmotionCard getEmotionCard(UUID diaryId);

    EmotionCardResponseDto.EmotionCardList getEmotionCardList(UUID userId, Long cursor, int size);
}
