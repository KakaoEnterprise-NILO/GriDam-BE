package nilo.gridam.domain.community.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@Data
@Builder
public class FeedRequestDto {
    @Schema(description = "피드 생성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UploadFeed {
        @Schema(example = "피드 내용")
        @NotEmpty
        @Size(max = 1000)
        private String content;

        @Schema(description = "공개 여부 (true = 공개, false = 비공개)", example = "true")
        @JsonProperty("public")
        private boolean isPublic;
    }

    @Schema(description = "피드 공개여부 수정 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateFeedPublicStatus {
        @Schema(description = "공개 여부", example = "true")
        @JsonProperty("public")
        private boolean isPublic;
    }
}
