package nilo.gridam.domain.community.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.converter.FeedConverter;
import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.dto.FeedResponseDto;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import nilo.gridam.domain.community.dto.CommentRequestDto;
import nilo.gridam.domain.community.dto.CommentResponseDto;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.service.CommentService;
import nilo.gridam.domain.community.converter.CommentConverter;
import nilo.gridam.global.auth.util.SecurityUtil;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/feed/{feedId}/comment")
@Tag(name = "comment", description = "댓글 API 입니다.")
public class CommentController {
    private final CommentService commentService;
    private final SecurityUtil securityUtil;

    @PostMapping
    @Operation(summary = "댓글 작성 API", description = "댓글을 작성하는 API 입니다.")
    public ApiResponse<CommentResponseDto.CreateComment> uploadComment (
            @PathVariable Long feedId,
            @RequestBody CommentRequestDto.CreateComment request) {
        UUID userId = securityUtil.getCurrentUserId();
        Comment comment = commentService.createComment(feedId, userId, request);
        return ApiResponse.onSuccess(CommentConverter.toCreateCommentDto(comment));
    }

    @GetMapping("/list")
    @Operation(summary = "댓글 목록 조회 API", description = "특정 피드에 달린 댓글 목록을 조회합니다.")
    public ApiResponse<CommentResponseDto.GetCommentList> getCommentList (
            @PathVariable Long feedId) {
        return ApiResponse.onSuccess(commentService.getCommentList(feedId));
    }

    //댓글 수정
    @PatchMapping("/{commentId}")
    @Operation(summary = "댓글 수정 API", description = "댓글 내용을 수정하는 API 입니다.")
    public ApiResponse<CommentResponseDto.UpdateComment> updateComment(
            @PathVariable Long commentId,
            @RequestBody CommentRequestDto.UpdateComment request) {
        UUID userId = securityUtil.getCurrentUserId();

        Comment updatedComment = commentService.updateComment(request, commentId, userId);

        return ApiResponse.onSuccess(CommentConverter.toUpdateCommentDto(updatedComment));
    }

    //댓글 삭제(id가 본인인지 확인
    @DeleteMapping("/{commentId}")
    @Operation(summary = "댓글 삭제 API", description = "댓글을 삭제하는 API입니다.")
    public ApiResponse<String> deleteComment(
            @PathVariable Long commentId
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        commentService.deleteComment(commentId, userId);
        return ApiResponse.onSuccess(null);
    }

}
