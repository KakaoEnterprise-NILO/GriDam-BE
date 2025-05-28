package nilo.gridam.domain.community.converter;

import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.dto.FeedResponseDto;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.user.entity.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class FeedConverter {

    //DTO -> Entity
    public static Feed toFeed(FeedRequestDto.UploadFeed request, User user, EmotionCard emotionCard) {
        return Feed.builder()
                .user(user)
                .emotionCard(emotionCard)
                .content(request.getContent())
                .isPublic(request.isPublic())
                .build();
    }

    public static FeedResponseDto.UpdateFeedPublicStatus toUpdatePublicStatusDto(Feed feed) {
        return FeedResponseDto.UpdateFeedPublicStatus.builder()
                .id(feed.getId())
                .isPublic(feed.isPublic())
                .updatedAt(feed.getUpdatedAt())
                .build();
    }

    //Entity -> DTO
    public static FeedResponseDto.UploadFeed toUploadFeedDto(Feed feed) {
        return FeedResponseDto.UploadFeed.builder()
                .id(feed.getId())
                .content(feed.getContent())
                .userId(feed.getUser().getId())
                .emotionCardId(feed.getEmotionCard().getId())
                .isPublic(feed.isPublic())
                .createdAt(feed.getCreatedAt())
                .updatedAt(feed.getUpdatedAt())
                .build();
    }

    public static FeedResponseDto.GetFeed toGetFeedDto(Feed feed) {
        return FeedResponseDto.GetFeed.builder()
                .id(feed.getId())
                .emotionCardId(feed.getEmotionCard().getId())
                .content(feed.getContent())
                .createdAt(feed.getCreatedAt())
                .updatedAt(feed.getUpdatedAt())
                .build();
    }

    public static FeedResponseDto.GetFeedList toGetFeedListDto(UUID userId, List<Feed> feedList) {
        List<FeedResponseDto.GetFeed> feedDtoList = feedList.stream()
                .map(FeedConverter::toGetFeedDto).collect(Collectors.toList());

        return FeedResponseDto.GetFeedList.builder()
                .userId(userId)
                .feedList(feedDtoList)
                .build();
    }

}
