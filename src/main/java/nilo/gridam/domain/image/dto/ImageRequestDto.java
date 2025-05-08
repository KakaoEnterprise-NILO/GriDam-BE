package nilo.gridam.domain.image.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.ElementKind;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@Data
@Builder
public class ImageRequestDto {
    @Schema(description = "일기 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SaveImage {

        @Schema(example = "이미지 URL")
        @NotEmpty
        private String url;

        @Schema(example = "이미지 타입")
        @NotEmpty
        private String imageType;

        @Schema(example = "이미지 감정태그")
        private String emotionTag;

        @Schema(example = "이미지 키워드")
        private String keyword;

        @Schema(example = "API ID")
        private String apiImageId;

        @Schema(example = "이미지 소스 사이트")
        private String imageSource;
    }
}