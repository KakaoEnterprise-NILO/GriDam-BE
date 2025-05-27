package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.entity.EmotionCard;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.OptionalDouble;
import java.util.UUID;

public interface EmotionCardRepository extends JpaRepository<EmotionCard, Long> {
        Optional<EmotionCard> findByDiaryId(UUID diaryId);
}
