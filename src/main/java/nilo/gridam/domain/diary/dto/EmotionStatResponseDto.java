package nilo.gridam.domain.diary.dto;

import lombok.*;
import nilo.gridam.domain.enums.Emotion;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@Builder
public class EmotionStatResponseDto {
    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class Period {
        private LocalDate date;

        private Map<Emotion, Double> emotion;
    }
    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class DayAvg {
        private String day;

        private Map<String, Double> emotion;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class DayAvgAggregation {
        private String day;

        private List<Map<String, Double>> emotions;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class WeeklyBias {
        private String bias;

        private double value;

        private String message;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class GetEmotionStatsByMonth {
        private int totalCount;
        private Map<Emotion, Integer> ratios;
    }
}
