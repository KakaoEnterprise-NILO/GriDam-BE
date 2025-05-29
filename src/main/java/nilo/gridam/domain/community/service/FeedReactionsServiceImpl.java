package nilo.gridam.domain.community.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.converter.FeedReactionsConverter;
import nilo.gridam.domain.community.dto.FeedReactionsRequestDto;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.entity.FeedReactions;
import nilo.gridam.domain.community.repository.FeedReactionsRepository;
import nilo.gridam.domain.community.repository.FeedRepository;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.service.NotificationService;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import nilo.gridam.domain.community.code.CommunityErrorStatus;
import nilo.gridam.domain.user.code.UserErrorStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FeedReactionsServiceImpl implements FeedReactionsService {

    private final FeedReactionsRepository feedReactionRepository;
    private final FeedRepository feedRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Override
    @Transactional
    public FeedReactions reactToFeed(Long feedId, UUID userId, FeedReactionsRequestDto.ReactToFeed request) {
        Optional<FeedReactions> existing = feedReactionRepository.findByFeedIdAndUserId(feedId, userId);

        //이미 피드에 해당하는 리액션이 존재하면 삭제
        if (existing.isPresent()) {
            feedReactionRepository.delete(existing.get());
            return null;
        }

        //피드에 해당하는 리액션이 없으면 생성 후 저장
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        FeedReactions newReaction = FeedReactionsConverter.toFeedReactions(user, feed, request);
        feedReactionRepository.save(newReaction);

        // 리액션 생성 시 알림 생성
        notificationService.createNotificationForUser(NoticeType.REACTION, feed.getId(), newReaction.getReactionType().toString(),
                feed.getContent(), feed.getEmotionCard().getCardImage().getUrl(), userId, feed.getUser().getId());

        return newReaction;
    }
}
