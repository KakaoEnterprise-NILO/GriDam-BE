package nilo.gridam.domain.community.service;

import nilo.gridam.domain.community.entity.CommentLikes;

import java.util.UUID;

public interface CommentLikesService {
    public CommentLikes likeComment(Long feedId, Long commentId, UUID userId);

    public void unlikeComment(Long feedId, Long commentId, UUID userId);
}
