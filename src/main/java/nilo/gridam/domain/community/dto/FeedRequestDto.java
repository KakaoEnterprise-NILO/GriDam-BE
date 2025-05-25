package nilo.gridam.domain.community.dto;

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
    }
}
