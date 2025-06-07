package nilo.gridam.domain.community.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.converter.FeedConverter;
import nilo.gridam.domain.community.dto.FeedRequestDto;
import nilo.gridam.domain.community.dto.FeedResponseDto;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.community.service.FeedService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    @PostMapping(value = "/upload/{emotionCardId}")
    @Operation(summary = "피드 업로드 API", description = "피드를 업로드하는 API 입니다.")
    public ApiResponse<FeedResponseDto.UploadFeed> uploadFeed(
            @RequestBody FeedRequestDto.UploadFeed request,
            @PathVariable Long emotionCardId) {
        UUID userId = securityUtil.getCurrentUserId();

        Feed feed = feedService.uploadFeed(request, userId, emotionCardId);
        return ApiResponse.onSuccess(FeedConverter.toUploadFeedDto(feed));
    }

    @PatchMapping("/{feedId}")
    @Operation(summary = "피드 수정 API", description = "피드 내용을 수정하는 API 입니다.")
    public ApiResponse<FeedResponseDto.UploadFeed> updateFeed(
            @PathVariable Long feedId,
            @RequestBody FeedRequestDto.UploadFeed request) {
        UUID userId = securityUtil.getCurrentUserId();

        Feed updatedFeed = feedService.updateFeed(request, feedId, userId);
        return ApiResponse.onSuccess(FeedConverter.toUploadFeedDto(updatedFeed));
    }

    @DeleteMapping("/{feedId}")
    @Operation(summary = "피드 삭제 API", description = "특정 피드를 삭제하는 API 입니다.")
    public ApiResponse<String> deleteFeed(@PathVariable Long feedId) {
        UUID userId = securityUtil.getCurrentUserId();
        feedService.deleteFeed(feedId, userId);
        return ApiResponse.onSuccess(null);
    }

    @GetMapping("/user/{targetId}")
    @Operation(summary = "피드 리스트 조회 API", description = "특정 유저의 피드 리스트를 조회하는 API 입니다.")
    public ApiResponse<FeedResponseDto.GetFeedList> getFeedList(@PathVariable UUID targetId) {
        UUID userId = securityUtil.getCurrentUserId();
        List<Feed> feedList = feedService.getFeedList(targetId, userId);

        return ApiResponse.onSuccess(FeedConverter.toGetFeedListDto(targetId, feedList));
    }

    @GetMapping("/{feedId}")
    @Operation(summary = "피드 상세 조회 API", description = "특정 유저의 특정 피드를 조회하는 API 입니다.")
    public ApiResponse<FeedResponseDto.GetFeed> getFeed(@PathVariable Long feedId, @RequestParam UUID userId) {
        Feed feed = feedService.getFeed(feedId, userId);

        return ApiResponse.onSuccess(FeedConverter.toGetFeedDto(feed));
    }
    @PatchMapping("/{feedId}/public")
    @Operation(summary = "피드 공개여부 수정 API", description = "피드의 공개 여부를 수정하는 API 입니다.")
    public ApiResponse<FeedResponseDto.UpdateFeedPublicStatus> updateFeedPublicStatus(
            @PathVariable Long feedId,
            @RequestBody FeedRequestDto.UpdateFeedPublicStatus request) {
        UUID userId = securityUtil.getCurrentUserId();

        Feed updatedFeed = feedService.updateFeedPublicStatus(feedId, userId, request);
        return ApiResponse.onSuccess(FeedConverter.toUpdatePublicStatusDto(updatedFeed));
    }

    @GetMapping("/following")
    @Operation(summary = "팔로우한 유저들의 피드 조회 API", description = "팔로우한 유저들의 공개 피드를 시간순으로 조회하는 API 입니다.")
    public ApiResponse<FeedResponseDto.GetFeedList> getFollowingFeeds(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Feed> feeds = feedService.getFollowingFeeds(userId, pageRequest);
        
        List<FeedResponseDto.GetFeed> feedDtos = feeds.getContent().stream()
                .map(FeedConverter::toGetFeedDto)
                .toList();

        FeedResponseDto.GetFeedList response = FeedResponseDto.GetFeedList.builder()
                .userId(userId)
                .feedList(feedDtos)
                .build();

        return ApiResponse.onSuccess(response);
    }
}