package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.diary.dto.EmotionStatRequestDto;
import nilo.gridam.domain.diary.dto.EmotionStatResponseDto;
import nilo.gridam.domain.diary.entity.EmotionStat;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public interface EmotionStatService {
    // 특정 기간(from~to) 동안의 감정 통계 조회
    List<EmotionStatResponseDto.Period> getEmotionStatsForPeriod(UUID userId, LocalDate from, LocalDate to);

    // 감정 통계 저장
    EmotionStat save(UUID userId, EmotionStatRequestDto emotionStatRequestDto);

    // 감정 통계 삭제
    void deleteById(String id);

    // 요일 마다의 감정 평균 조회
    List<EmotionStatResponseDto.DayAvg> getDayAverage(UUID userId);

    // 최근 7일간 감정 편향 조회
    EmotionStatResponseDto.WeeklyBias getWeeklyBias(UUID userId);

    // 감정 별 해시태그 조회(단어 + 빈도수)
    Map<Emotion, Map<String, Integer>> getEmotionHashtags(UUID userId);

    // 월단위 감정 통계 조회
    public EmotionStatResponseDto.GetEmotionStatsByMonth getEmotionStatsByMonth(UUID userId, int year, int month);
}
