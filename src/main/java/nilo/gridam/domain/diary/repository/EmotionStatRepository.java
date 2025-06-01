package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.dto.EmotionStatResponseDto;
import nilo.gridam.domain.diary.entity.EmotionStat;
import java.util.Optional;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface EmotionStatRepository extends MongoRepository<EmotionStat, String> {
    // 특정 기간(from~to) 동안의 감정 통계 조회
    @Query("{ 'userId': ?0, 'date': { '$gte': ?1, '$lte': ?2 } }")
    List<EmotionStat> findByUserIdAndDateBetween(UUID userId, Date from, Date to);

    // 요일 별 감정 통계 저장
    @Aggregation(pipeline = {
            "{ '$match': { 'userId': ?0 } }",
            "{ '$group': { '_id': '$day', 'emotions': { '$push': '$emotion' } } }",
            "{ '$project': { " +
                    "'day': '$_id', " +
                    "'emotions': 1, " +
                    "'_id': 0 " +
                    "} }",
            "{ '$sort': { 'day': 1 } }"
    })
    List<EmotionStatResponseDto.DayAvgAggregation> getEmotionsGroupedByDay(UUID userId);

    List<EmotionStat> findByUserId(UUID userId);

    @Query("{ 'userId': ?0, 'date': { '$gte': ?1 } }")
    List<EmotionStat> findByUserIdAndDateGreaterThanEqual(UUID userId, LocalDate oneWeekAgo);

    Optional<EmotionStat> findByUserIdAndDate(UUID userId, LocalDate date);
}
