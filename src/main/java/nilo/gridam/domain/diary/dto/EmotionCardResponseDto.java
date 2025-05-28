package nilo.gridam.domain.diary.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import nilo.gridam.domain.diary.entity.Hashtag;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.image.entity.ImageFile;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class EmotionCardResponseDto {
    @Schema(description = "일기 감정 카드 조회 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class getEmotionCard {
        @Schema(example = "일기 작성 날짜")
        private LocalDate date;

        @Schema(example = "일기 작성 요일")
        private String day;

        @Schema(example = "감정 통계")

        private Map<Emotion, Double> emotion;

        @Schema(example = "해시태그 목록")
        private List<String> hashtags;

        @Schema(example = "감정 카드 사진 url")
        private String url;
    }
}
