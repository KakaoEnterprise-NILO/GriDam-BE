package nilo.gridam.domain.diary.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import nilo.gridam.domain.enums.Emotion;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class EmotionCardResponseDto {
    @Schema(description = "감정 카드 조회 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class getEmotionCard {
        @Schema(example = "감정 통계")

        private Map<Emotion, Double> emotion;

        @Schema(example = "해시태그 목록")
        private List<String> hashtags;

        @Schema(example = "감정 카드 사진 url")
        private String url;
    }

    @Schema(description = "카드 목록 조회 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class EmotionCardList {
        @Schema(example = "카드 목록")
        private List<CardInfo> cardInfoList;

        @Schema(example = "다음 커서")
        private Long nextCursor;

        @Schema(example = "다음 페이지 존재 여부")
        private boolean hasNext;

        @Getter
        @AllArgsConstructor
        @NoArgsConstructor
        @Builder
        public static class CardInfo {
            private String cardImageUrl;
            private Long emotionCardId;
            private Emotion emotion;
            private LocalDate createdAt;
        }
    }

    @Schema(description = "감정 카드 이미지 다운로드 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class getEmotionCardImage {

        @Schema(description = "감정 카드 ID", example = "1")
        private Long emotionCardId;

        @Schema(description = "감정 카드 이미지 URL", example = "https://cdn.gridam.com/image/12345.png")
        private String imageUrl;

    }

    @Schema(description = "감정 카드 정보 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class EmotionCardInfo {

        private String cardImageUrl;
        private Long emotionCardId;
        private Emotion emotion;
        private List<Map<String, Double>> emotions;
        private List<HashtagDto> hashtags;
    }

    @Schema(description = "감정 카드 이미지 조회 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class EmotionCardImageInfo {

        private String cardImageUrl;
        private Long emotionCardId;
        private Emotion emotion;
        //통계 포함
        private List<Map<String, Double>> emotions;
        private List<HashtagDto> hashtags;
    }
}
