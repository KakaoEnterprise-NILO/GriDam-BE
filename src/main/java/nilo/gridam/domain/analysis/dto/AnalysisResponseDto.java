package nilo.gridam.domain.analysis.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import nilo.gridam.domain.diary.entity.Diary;

public class AnalysisResponseDto {
    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class CreateAnalysis {
        private Long id;
        private String analysis;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class GetAnalysis {
        private Long id;
        private String analysis;
    }
}
