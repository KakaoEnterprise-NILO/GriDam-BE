package nilo.gridam.domain.community.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@Data
@Builder
public class CommentLikesResponseDto {
    @Schema(description = "댓글 좋아요 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class LikeComment {
        private Long id;
        private Long commentId;
        private UUID userId;
    }
}
