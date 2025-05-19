package nilo.gridam.domain.community.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.converter.FeedConverter;
import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.dto.FeedResponseDto;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.service.FeedService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/feed")
@Tag(name = "feed", description = "피드 API 입니다.")
public class FeedController{
    private final FeedService feedService;
    private final SecurityUtil securityUtil;

    @PostMapping(value = "/upload")
    public ApiResponse<FeedResponseDto.UploadFeed> uploadFeed(
            @RequestBody FeedRequestDto.UploadFeed request,
            @RequestParam Long emotionCardId) {
        UUID userId = securityUtil.getCurrentUserId();

        Feed feed = feedService.uploadFeed(request, userId, emotionCardId);
        return ApiResponse.onSuccess(FeedConverter.toUploadFeedDto(feed));
    }

    @PatchMapping("/{feedId}")
    public ApiResponse<FeedResponseDto.UploadFeed> updateFeed(
            @PathVariable Long feedId,
            @RequestBody FeedRequestDto.UploadFeed request) {
        UUID userId = securityUtil.getCurrentUserId();

        Feed updatedFeed = feedService.updateFeed(request, feedId, userId);
        return ApiResponse.onSuccess(FeedConverter.toUploadFeedDto(updatedFeed));
    }

    @DeleteMapping("/{feedId}")
    public ApiResponse<String> deleteFeed(@PathVariable Long feedId) {
        UUID userId = securityUtil.getCurrentUserId();
        feedService.deleteFeed(feedId, userId);
        return ApiResponse.onSuccess(null);
    }

    @GetMapping
    public ApiResponse<FeedResponseDto.GetFeedList> getFeedList(@RequestParam UUID userId) {
        List<Feed> feedList = feedService.getFeedList(userId);

        return ApiResponse.onSuccess(FeedConverter.toGetFeedListDto(userId, feedList));
    }

    @GetMapping("/{feedId}")
    public ApiResponse<FeedResponseDto.GetFeed> getFeed(@PathVariable Long feedId, @RequestParam UUID userId) {
        Feed feed = feedService.getFeed(feedId, userId);

        return ApiResponse.onSuccess(FeedConverter.toGetFeedDto(feed));
    }
}