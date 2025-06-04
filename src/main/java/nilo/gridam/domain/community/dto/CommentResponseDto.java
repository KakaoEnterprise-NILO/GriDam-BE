package nilo.gridam.domain.community.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import nilo.gridam.domain.community.entity.Feed;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@Data
@Builder
public class CommentResponseDto {

    @Schema(description = "댓글 작성 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateComment {
        private Long id;
        private Long feedId;
        private UUID userId;
        private String content;
        private Long parentCommentId;
    }

    @Schema(description = "댓글 리스트 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetCommentList {
        private Long feedId;
        List<CommentResponseDto.GetComment> commentList;
    }

    @Schema(description = "댓글 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetComment {
        private Long id;
        private UUID userId;
        private String content;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private List<GetComment> childComments;
    }

    @Schema(description = "댓글 수정 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateComment {
        private Long id;
        private String content;
    }
}