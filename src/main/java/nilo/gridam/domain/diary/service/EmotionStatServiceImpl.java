package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.diary.converter.EmotionStatConverter;
import nilo.gridam.domain.diary.dto.EmotionStatRequestDto;
import nilo.gridam.domain.diary.dto.EmotionStatResponseDto;
import nilo.gridam.domain.diary.entity.EmotionStat;
import nilo.gridam.domain.diary.repository.EmotionStatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class EmotionStatServiceImpl implements EmotionStatService {

    private final EmotionStatRepository emotionStatRepository;

    // 감정 통계 저장
    @Override
    public EmotionStat save(UUID userId, EmotionStatRequestDto emotionStatRequestDto) {
        EmotionStat emotionStat = EmotionStatConverter.toEntity(userId, emotionStatRequestDto);
        return emotionStatRepository.save(emotionStat);
    }

    // 감정 통계 삭제
    @Override
    public void deleteById(String id) {
        emotionStatRepository.deleteById(id);
    }

    // 특정 기간(from~to) 동안의 감정 통계 조회
    @Override
    public List<EmotionStatResponseDto.Period> getEmotionStatsForPeriod(UUID userId, LocalDate from, LocalDate to) {
        ZoneId zone = ZoneId.systemDefault();
        Date fromDate = Date.from(from.atStartOfDay(zone).toInstant());
        Date toDate = Date.from(to.atTime(LocalTime.MAX).atZone(zone).toInstant()); // 하루 끝까지 포함

        List<EmotionStat> stats = emotionStatRepository.findByUserIdAndDateBetween(userId, fromDate, toDate);
        return stats.stream()
                .map(EmotionStatConverter::toPeriodDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmotionStatResponseDto.GetEmotionStatsByMonth getEmotionStatsByMonth(UUID userId, int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        ZoneId zone = ZoneId.systemDefault();
        Date from = Date.from(startDate.atStartOfDay(zone).toInstant());
        Date to = Date.from(endDate.atTime(LocalTime.MAX).atZone(zone).toInstant());

        List<EmotionStat> stats = emotionStatRepository.findByUserIdAndDateBetween(userId, from, to);

        Map<Emotion, Double> emotionSum = new HashMap<>();
        double total = 0.0;

        for (EmotionStat stat : stats) {
            for (Map.Entry<Emotion, Double> entry : stat.getEmotion().entrySet()) {
                emotionSum.merge(entry.getKey(), entry.getValue(), Double::sum);
                total += entry.getValue();
            }
        }

        Map<Emotion, Integer> emotionRatio = new HashMap<>();
        for (Map.Entry<Emotion, Double> entry : emotionSum.entrySet()) {
            double ratio = (total == 0.0) ? 0.0 : entry.getValue() / total;
            emotionRatio.put(entry.getKey(), (int) Math.round(ratio * 100));
        }

        return EmotionStatConverter.toGetEmotionStatByMonthDto(stats, emotionRatio);
    }


    // 요일 마다의 감정 평균 조회
    @Override
    public List<EmotionStatResponseDto.DayAvg> getDayAverage(UUID userId) {
        List<EmotionStatResponseDto.DayAvgAggregation> rawStats = emotionStatRepository.getEmotionsGroupedByDay(userId);

        return rawStats.stream()
                .map(dayStat -> {
                    Map<String, List<Double>> emotionMap = new HashMap<>();

                    // 감정별로 값을 리스트로 수집
                    for (Map<String, Double> emotion : dayStat.getEmotions()) {
                        for (Map.Entry<String, Double> entry : emotion.entrySet()) {
                            emotionMap
                                    .computeIfAbsent(entry.getKey(), k -> new ArrayList<>())
                                    .add(entry.getValue());
                        }
                    }

                    // 평균 계산
                    Map<String, Double> emotionAvg = new HashMap<>();
                    for (Map.Entry<String, List<Double>> entry : emotionMap.entrySet()) {
                        List<Double> values = entry.getValue();
                        double avg = values.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
                        emotionAvg.put(entry.getKey(), avg);
                    }

                    return new EmotionStatResponseDto.DayAvg(dayStat.getDay(), emotionAvg);
                })
                .collect(Collectors.toList());
    }

    // 최근 7일간 감정 편향 조회
    @Override
    public EmotionStatResponseDto.WeeklyBias getWeeklyBias(UUID userId) {
        LocalDate to = LocalDate.now();
        LocalDate from = to.minusDays(6); // 최근 7일

        // LocalDate를 Date로 변환
        Date fromDate = Date.from(from.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date toDate = Date.from(to.atStartOfDay(ZoneId.systemDefault()).toInstant());

        List<EmotionStat> stats = emotionStatRepository.findByUserIdAndDateBetween(userId, fromDate, toDate);

        Map<String, Double> emotionSum = new HashMap<>();
        double total = 0.0;

        for (EmotionStat stat : stats) {
            for (Map.Entry<Emotion, Double> entry : stat.getEmotion().entrySet()) {
                emotionSum.merge(entry.getKey().getValue(), entry.getValue(), Double::sum);
                total += entry.getValue();
            }
        }

        if (total == 0.0 || emotionSum.isEmpty()) {
            return EmotionStatResponseDto.WeeklyBias.builder()
                    .bias(null)
                    .value(0.0)
                    .message("감정 데이터가 충분하지 않습니다.")
                    .build();
        }

        // 감정 비율 계산
        Map<String, Double> emotionRatio = new HashMap<>();
        for (String key : emotionSum.keySet()) {
            emotionRatio.put(key, emotionSum.get(key) / total);
        }

        // 임계값 이상인 감정 찾기
        final double threshold = 0.7;
        Optional<Map.Entry<String, Double>> biasedEmotion = emotionRatio.entrySet()
                .stream()
                .filter(e -> e.getValue() >= threshold)
                .findFirst();

        if (biasedEmotion.isPresent()) {
            String bias = biasedEmotion.get().getKey();
            double value = biasedEmotion.get().getValue();

            return EmotionStatResponseDto.WeeklyBias.builder()
                    .bias(bias)
                    .value(value)
                    .message("최근 7일간 " + bias + " 감정이 전체 감정의 " +
                            String.format("%.0f", value * 100) + "%를 차지했습니다. 편향이 감지되었습니다.")
                    .build();
        }

        return EmotionStatResponseDto.WeeklyBias.builder()
                .bias(null)
                .value(0.0)
                .message("특정 감정에 대한 편향은 감지되지 않았습니다.")
                .build();
    }

    // 지난 1주일의 감정 별 해시태그 조회(단어 + 빈도수)
    @Override
    public Map<Emotion, Map<String, Integer>> getEmotionHashtags(UUID userId) {
        LocalDate oneWeekAgo = LocalDate.now().minusDays(7);
        List<EmotionStat> stats = emotionStatRepository.findByUserIdAndDateGreaterThanEqual(userId, oneWeekAgo);

        Map<Emotion, Map<String, Integer>> emotionHashtags = new HashMap<>();

        for (EmotionStat stat : stats) {
            Map<Emotion, Double> emotions = stat.getEmotion();
            List<String> hashtags = stat.getHashtag();

            // 대표 감정 찾기 (가장 높은 수치의 감정)
            Emotion dominantEmotion = emotions.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(null);

            if (dominantEmotion != null) {
                // 대표 감정에만 해시태그 매핑
                emotionHashtags.putIfAbsent(dominantEmotion, new HashMap<>());
                Map<String, Integer> freqMap = emotionHashtags.get(dominantEmotion);

                for (String tag : hashtags) {
                    freqMap.put(tag, freqMap.getOrDefault(tag, 0) + 1);
                }
            }
        }
        return emotionHashtags;
    }
}
