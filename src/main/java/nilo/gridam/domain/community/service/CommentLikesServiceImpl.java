package nilo.gridam.domain.community.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.code.CommunityErrorStatus;
import nilo.gridam.domain.community.converter.CommentLikesConverter;
import nilo.gridam.domain.community.dto.CommentLikesRequestDto;
import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.repository.FeedRepository;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.service.NotificationService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.repository.CommentRepository;
import nilo.gridam.domain.community.repository.CommentLikesRepository;
import nilo.gridam.global.exception.RestApiException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentLikesServiceImpl implements CommentLikesService {

    private final UserRepository userRepository;
    private final FeedRepository feedRepository;
    private final CommentRepository commentRepository;
    private final CommentLikesRepository commentLikesRepository;
    private final NotificationService notificationService;

    @Override
    @Transactional
    public CommentLikes likeComment(Long feedId, Long commentId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.COMMENT_NOT_FOUND));

        boolean alreadyLiked = commentLikesRepository.existsByUserAndComment(user, comment);
        if (alreadyLiked) {
            throw new RestApiException(CommunityErrorStatus.ALREADY_LIKED_COMMENT);
        }

        CommentLikes commentLike = CommentLikesConverter.toCommentLikes(user, comment);
        commentLikesRepository.save(commentLike);

        // 댓글 좋아요 시 알림 생성
        notificationService.createNotificationForUser(NoticeType.COMMENT_LIKE, comment.getId(), "댓글 좋아요",
                comment.getContent(), feed.getEmotionCard().getCardImage().getUrl(), userId, comment.getUser().getId());

        return commentLike;
    }

    @Override
    @Transactional
    public void unlikeComment(Long feedId, Long commentId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.COMMENT_NOT_FOUND));

        CommentLikes commentLike = commentLikesRepository.findByUserAndComment(user, comment)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.COMMENT_LIKE_NOT_FOUND));

        commentLikesRepository.delete(commentLike);
    }
}
