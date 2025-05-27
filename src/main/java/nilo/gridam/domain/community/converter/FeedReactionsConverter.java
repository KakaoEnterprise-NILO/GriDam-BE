package nilo.gridam.domain.community.converter;

import nilo.gridam.domain.community.dto.FeedReactionsRequestDto;
import nilo.gridam.domain.community.dto.FeedReactionsResponseDto;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.entity.FeedReactions;
import nilo.gridam.domain.user.entity.User;

public class FeedReactionsConverter {
    public static FeedReactions toFeedReactions(User user, Feed feed, FeedReactionsRequestDto.ReactToFeed request) {
        return FeedReactions.builder()
                .user(user)
                .feed(feed)
                .reactionType(request.getReactionType())
                .build();
    }

    public static FeedReactionsResponseDto.ReactToFeed toReactToFeedDto(FeedReactions feedReactions) {
        return FeedReactionsResponseDto.ReactToFeed.builder()
                .id(feedReactions.getId())
                .feedId(feedReactions.getFeed().getId())
                .userId(feedReactions.getUser().getId())
                .reactionType(feedReactions.getReactionType())
                .build();
    }
}
