package nilo.gridam.domain.community.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.code.CommunityErrorStatus;
import nilo.gridam.domain.community.converter.CommentConverter;
import nilo.gridam.domain.community.dto.CommentRequestDto;
import nilo.gridam.domain.community.dto.CommentResponseDto;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.repository.CommentRepository;
import nilo.gridam.domain.community.repository.FeedRepository;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.service.NotificationService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final UserRepository userRepository;
    private final FeedRepository feedRepository;
    private final CommentRepository commentRepository;
    private final NotificationService notificationService;

    @Override
    @Transactional
    public Comment createComment(Long feedId, UUID userId, CommentRequestDto.CreateComment request) {
        //user와 feed 찾기
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        Comment parentComment = null;

        if(request.getParentCommentId() != null) {
            parentComment = commentRepository.findById(request.getParentCommentId())
                    .orElseThrow(() -> new RestApiException(CommunityErrorStatus.COMMENT_NOT_FOUND));
        }

        //comment 엔티티 생성
        Comment comment = CommentConverter.toComment(feed, user, parentComment, request);
        commentRepository.save(comment);

        // 댓글 작성 시 알림 생성
        notificationService.createNotification(NoticeType.COMMENT, comment.getId(),
                "댓글 작성", comment.getContent(), feed.getEmotionCard()
                        .getCardImage().getUrl(), userId, feed.getUser().getId());

        return comment;
    }


    @Override
    @Transactional(readOnly = true)
    public CommentResponseDto.GetCommentList getCommentList(Long feedId) {
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        List<Comment> allComments = commentRepository.findAllByFeedId(feedId);

        Map<Long, CommentResponseDto.GetComment> map = new HashMap<>();
        List<CommentResponseDto.GetComment> rootComments = new ArrayList<>();

        for (Comment comment : allComments) {
            CommentResponseDto.GetComment dto = CommentConverter.toGetCommentDto(comment);
            dto.setChildComments(new ArrayList<>());
            map.put(dto.getId(), dto);
        }

        for (Comment comment : allComments) {
            Long parentId = comment.getParentComment() != null ? comment.getParentComment().getId() : null;
            CommentResponseDto.GetComment dto = map.get(comment.getId());
            if (parentId == null) {
                rootComments.add(dto);
            } else {
                map.get(parentId).getChildComments().add(dto);
            }
        }

        CommentResponseDto.GetCommentList result = new CommentResponseDto.GetCommentList();
        result.setFeedId(feed.getId());
        result.setCommentList(rootComments);
        return result;
    }

    @Override
    @Transactional
    public Comment updateComment(CommentRequestDto.UpdateComment request, Long commentId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.COMMENT_NOT_FOUND));

        // 작성자 본인인지 확인
        if (!comment.getUser().getId().equals(user.getId())) {
            throw new RestApiException(CommunityErrorStatus.UNAUTHORIZED_COMMENT_EDIT);
        }

        // 수정 적용
        comment.setContent(request.getContent());

        return commentRepository.save(comment);
    }

    @Override
    @Transactional
    public void deleteComment(Long commentId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.COMMENT_NOT_FOUND));

        // 작성자 본인인지 확인
        if (!comment.getUser().getId().equals(user.getId())) {
            throw new RestApiException(CommunityErrorStatus.UNAUTHORIZED_COMMENT_DELETE);
        }

        commentRepository.delete(comment);
    }
}
