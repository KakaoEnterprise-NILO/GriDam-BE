package nilo.gridam.domain.analysis.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.enums.EntityType;

import java.util.UUID;

@Builder
@Data
@NoArgsConstructor
public class AnalysisRequestDto {
    @Schema(description = "일기 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateAnalysis {
        @Schema(example = "그림일기 id")
        @NotNull(message = "그림일기 id는 필수입니다.")
        private UUID diaryId;

        @Schema(example = "그림일기 이미지 url")
        @NotEmpty(message = "이미지 url은 필수입니다.")
        private String url;

        @Schema(example = "그림일기 내용")
        @NotEmpty(message = "일기 내용은 필수입니다.")
        private String content;
    }

}