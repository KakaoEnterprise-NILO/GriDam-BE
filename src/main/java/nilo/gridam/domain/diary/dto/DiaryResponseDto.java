package nilo.gridam.domain.diary.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import nilo.gridam.domain.enums.Emotion;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@NoArgsConstructor
@Data
@Builder
public class DiaryResponseDto {
    @Schema(description = "일기 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateDiary {
        private UUID id;
        private String imageUrl;
        private String title;
        private String content;
        private String summary;
        private Emotion emotion;
        private String phrase;
        private String source;
        @Builder.Default
        private List<String> hashtags = new ArrayList<>();
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Schema(description = "일기 감정 분석 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class EmotionAnalysis {
        private String summary;
        private Emotion mainEmotion;
        @Builder.Default
        private Map<Emotion, Double> emotions = new HashMap<>();
        @Builder.Default
        private List<String> hashtags = new ArrayList<>();
        private String keyword;
        private String phrase;
        private String source;
    }

    @Schema(description = "일기 상세조회 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetDiary {
        private String title;
        private String content;
        private String imageUrl;
    }

    @Schema(description = "사용자가 일기를 작성한 최초의 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WriteDiary {
        private String title;
        private String content;
        private String imageUrl;
        private UUID diaryId;
    }
  
    @Schema(description = "일기 리스트 조회(개별 일기) DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder 
    public static class GetDiaryListItem {
        private UUID diaryId;
        private String title;
        private String content;
        private LocalDate date;
        private String imageUrl;
        private List<String> hashtags;

    }
}
