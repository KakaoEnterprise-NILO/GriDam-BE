package nilo.gridam.domain.community.converter;

import nilo.gridam.domain.community.dto.CommentLikesRequestDto;
import nilo.gridam.domain.community.dto.CommentLikesResponseDto;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.user.entity.User;

public class CommentLikesConverter {
    public static CommentLikes toCommentLikes(User user, Comment comment) {
        return CommentLikes.builder()
                .user(user)
                .comment(comment)
                .build();
    }

    public static CommentLikesResponseDto.LikeComment toLikeCommentDto(CommentLikes commentLikes) {
        return CommentLikesResponseDto.LikeComment.builder()
                .id(commentLikes.getId())
                .commentId(commentLikes.getComment().getId())
                .userId(commentLikes.getUser().getId())
                .build();
    }
}
