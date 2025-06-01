package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.entity.EmotionCard;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface EmotionCardCustomRepository {

    Slice<EmotionCard> findEmotionCardsByUserId(UUID userId, Long cursor, int size, boolean isMyCard);
}