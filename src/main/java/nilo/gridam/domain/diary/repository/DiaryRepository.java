package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.user.entity.User;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.time.LocalDate;

public interface DiaryRepository extends JpaRepository<Diary, UUID> {

    int countByUserId(UUID userId);

    @Query("SELECT d FROM Diary d " +
            "JOIN FETCH d.emotionCard ec " +
            "LEFT JOIN FETCH ec.hashtags " +
            "WHERE d.createdAt BETWEEN :startDate AND :endDate " +
            "ORDER BY d.createdAt DESC")
    List<Diary> findMonthlyDiariesWithEmotionCard(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    Optional<Diary> findByUserAndCreatedAtBetween(User user, LocalDateTime start, LocalDateTime end);

    List<Diary> findAllByUserOrderByCreatedAtDesc(User user);
}