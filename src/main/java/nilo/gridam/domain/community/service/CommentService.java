package nilo.gridam.domain.community.service;

import nilo.gridam.domain.community.dto.CommentRequestDto;
import nilo.gridam.domain.community.dto.CommentResponseDto;
import nilo.gridam.domain.community.entity.Comment;

import java.util.List;
import java.util.UUID;

public interface CommentService {
    public Comment createComment(Long feedId, UUID userId, CommentRequestDto.CreateComment request);

    public CommentResponseDto.GetCommentList getCommentList(Long feedId);

    public Comment updateComment(CommentRequestDto.UpdateComment request, Long commentId, UUID userId);

    public void deleteComment(Long commentId, UUID userId);
}
