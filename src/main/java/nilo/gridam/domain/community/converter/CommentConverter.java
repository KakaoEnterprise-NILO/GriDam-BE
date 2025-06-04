package nilo.gridam.domain.community.converter;

import jakarta.persistence.*;
import nilo.gridam.domain.community.dto.CommentRequestDto;
import nilo.gridam.domain.community.dto.CommentResponseDto;
import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.dto.FeedResponseDto;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.user.entity.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class CommentConverter {
    public static Comment toComment(Feed feed, User user, Comment parentComment, CommentRequestDto.CreateComment request) {
        return Comment.builder()
                .feed(feed)
                .user(user)
                .content(request.getContent())
                .parentComment(parentComment)
                .build();
    }

    public static CommentResponseDto.CreateComment toCreateCommentDto(Comment comment) {
        return CommentResponseDto.CreateComment.builder()
                .id(comment.getId())
                .feedId(comment.getFeed().getId())
                .userId(comment.getUser().getId())
                .content(comment.getContent())
                .parentCommentId(comment.getParentComment() != null ? comment.getParentComment().getId() : null)
                .build();
    }


    public static CommentResponseDto.GetComment toGetCommentDto(Comment comment) {
        return CommentResponseDto.GetComment.builder()
                .id(comment.getId())
                .userId(comment.getUser().getId())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .childComments(new java.util.ArrayList<>())
                .build();
    }

    public static CommentResponseDto.GetCommentList toGetCommentListDto(Feed feed, List<CommentResponseDto.GetComment> comments) {
        return CommentResponseDto.GetCommentList.builder()
                .feedId(feed.getId())
                .commentList(comments)
                .build();
    }

    public static CommentResponseDto.UpdateComment toUpdateCommentDto(Comment comment) {
        return CommentResponseDto.UpdateComment.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .build();
    }
}
