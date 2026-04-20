package nilo.gridam.domain.community.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.code.CommunityErrorStatus;
import nilo.gridam.domain.community.converter.FeedConverter;
import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.repository.FeedRepository;
import nilo.gridam.domain.diary.code.EmotionCardErrorStatus;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.diary.repository.EmotionCardRepository;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.service.NotificationService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FeedServiceImpl implements FeedService {

    private final UserRepository userRepository;
    private final FeedRepository feedRepository;
    private final EmotionCardRepository emotionCardRepository;
    private final NotificationService notificationService;

    @Override
    @Transactional
    public Feed uploadFeed(FeedRequestDto.UploadFeed request, UUID userId, Long emotionCardId) {
        //user와 emotionCard 찾기
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        EmotionCard emotionCard = emotionCardRepository.findById(emotionCardId)
                .orElseThrow(() -> new RestApiException(EmotionCardErrorStatus.EMOTION_CARD_NOT_FOUND));

        // 사용자 본인의 감정 카드인지 확인
        if (!emotionCard.getDiary().getUser().getId().equals(user.getId())) {
            throw new RestApiException(CommunityErrorStatus.UNAUTHORIZED_FEED_CREATION);
        }

        //feed 엔티티 생성
        Feed feed = FeedConverter.toFeed(request, user, emotionCard);
        feedRepository.save(feed);

        // 피드 업로드 시 알림 생성
        notificationService.createNotificationForFollowers(NoticeType.FEED, feed.getId(),
                "피드 업로드", feed.getContent(), emotionCard.getCardImageUrl(), userId);

        return feed;
    }

    @Override
    @Transactional
    public Feed updateFeed(FeedRequestDto.UploadFeed request, Long feedId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        // 작성자 본인인지 확인
        if (!feed.getUser().getId().equals(user.getId())) {
            throw new RestApiException(UserErrorStatus.USER_FORBIDDEN);
        }

        // 수정 적용
        feed.setContent(request.getContent());

        return feedRepository.save(feed);
    }

    @Override
    @Transactional
    public void deleteFeed(Long feedId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        // 작성자 본인인지 확인
        if (!feed.getUser().getId().equals(user.getId())) {
            throw new RestApiException(UserErrorStatus.USER_FORBIDDEN);
        }

        feedRepository.delete(feed);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Feed> getFeedList(UUID targetUserId, UUID currentUserId) {
        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        if (targetUserId.equals(currentUserId)) {
            return feedRepository.findAllByUserId(targetUserId);
        } else {
            return feedRepository.findAllByUserIdAndIsPublicTrue(targetUserId);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Feed getFeed(Long feedId, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        // 본인이 작성한 피드는 공개여부와 관계없이 반환
        // 타인이 작성한 피드는 공개 상태인 경우에만 반환
        if (!feed.getUser().getId().equals(user.getId()) && !feed.isPublic()) {
            throw new RestApiException(UserErrorStatus.USER_FORBIDDEN);
        }

        return feed;
    }

    @Override
    @Transactional
    public Feed updateFeedPublicStatus(Long feedId, UUID userId,
                                       FeedRequestDto.UpdateFeedPublicStatus request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new RestApiException(CommunityErrorStatus.FEED_NOT_FOUND));

        if (!feed.getUser().getId().equals(user.getId())) {
            throw new RestApiException(UserErrorStatus.USER_FORBIDDEN);
        }

        feed.setPublic(request.isPublic());
        return feedRepository.save(feed);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Feed> getFollowingFeeds(UUID userId, Pageable pageable) {
        // 사용자 존재 여부 확인
        userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 팔로우한 유저들의 공개 피드 조회
        return feedRepository.findFeedsFromFollowedUsers(userId, pageable);
    }
}
