package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.entity.EmotionCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmotionCardRepository extends JpaRepository<EmotionCard, Long> {
}
