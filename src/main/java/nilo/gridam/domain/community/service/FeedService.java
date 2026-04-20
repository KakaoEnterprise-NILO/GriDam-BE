package nilo.gridam.domain.community.service;

import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.entity.Feed;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface FeedService {

    public Feed uploadFeed(FeedRequestDto.UploadFeed request, UUID userId, Long emotionCardId);

    public Feed updateFeed(FeedRequestDto.UploadFeed request, Long feedId, UUID userId);

    public void deleteFeed(Long feedId, UUID userId);

    public Feed getFeed(Long feedId, UUID userId);

    public Feed updateFeedPublicStatus(Long feedId, UUID userId,
                                       FeedRequestDto.UpdateFeedPublicStatus request);

    public List<Feed> getFeedList(UUID targetUserId, UUID currentUserId);

    public Page<Feed> getFollowingFeeds(UUID userId, Pageable pageable);
}
