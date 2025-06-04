package nilo.gridam.domain.community.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@Data
@Builder
public class CommentRequestDto {
    @Schema(description = "댓글 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateComment {
        @Schema(example = "댓글 내용")
        @NotEmpty
        @Size(max = 1000)
        private String content;

        @Schema(description = "상위 댓글 ID (없으면 null)", example = "42")
        private Long parentCommentId;
    }

    @Schema(description = "댓글 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateComment {
        @Schema(example = "댓글 수정 내용")
        @NotEmpty
        @Size(max = 1000)
        private String content;
    }
}
