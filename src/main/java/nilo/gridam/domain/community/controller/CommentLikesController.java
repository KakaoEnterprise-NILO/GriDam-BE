package nilo.gridam.domain.community.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.converter.CommentLikesConverter;
import nilo.gridam.domain.community.dto.CommentLikesRequestDto;
import nilo.gridam.domain.community.dto.CommentLikesResponseDto;
import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.community.service.CommentLikesService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/feed/{feedId}/comment/{commentId}/like")
@Tag(name = "commentLikes", description = "댓글 좋아요 API 입니다.")
public class CommentLikesController {
    private final CommentLikesService commentLikesService;
    private final SecurityUtil securityUtil;

    @PostMapping
    @Operation(summary = "댓글 좋아요 API", description = "댓글에 좋아요를 누르는 API 입니다.")
    public ApiResponse<CommentLikesResponseDto.LikeComment> likeComment (
            @PathVariable Long feedId, @PathVariable Long commentId) {
        UUID userId = securityUtil.getCurrentUserId();
        CommentLikes commentLikes = commentLikesService.likeComment(feedId, commentId, userId);
        return ApiResponse.onSuccess(CommentLikesConverter.toLikeCommentDto(commentLikes));
    }

    @DeleteMapping()
    @Operation(summary = "댓글 좋아요 취소 API", description = "댓글 좋아요를 취소하는 API입니다.")
    public ApiResponse<String> deleteCommentLikes(
            @PathVariable Long feedId, @PathVariable Long commentId
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        commentLikesService.unlikeComment(feedId, commentId, userId);
        return ApiResponse.onSuccess(null);
    }
}
