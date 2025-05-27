package nilo.gridam.domain.community.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.community.converter.CommentLikesConverter;
import nilo.gridam.domain.community.converter.FeedReactionsConverter;
import nilo.gridam.domain.community.dto.CommentLikesResponseDto;
import nilo.gridam.domain.community.dto.FeedReactionsRequestDto;
import nilo.gridam.domain.community.dto.FeedReactionsResponseDto;
import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.community.entity.FeedReactions;
import nilo.gridam.domain.community.service.CommentLikesService;
import nilo.gridam.domain.community.service.FeedReactionsService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/feed/{feedId}/reaction")
@Tag(name = "feedReactions", description = "피드 반응 API 입니다.")
public class FeedReactionsController {
    private final SecurityUtil securityUtil;
    private final FeedReactionsService feedReactionsService;

    @PostMapping
    @Operation(summary = "피드 반응 토글 API", description = "피드에 반응을 등록/취소하는 API 입니다. 피드에 이미 반응이 등록되어있으면 피드 반응을 취소합니다.")
    public ApiResponse<FeedReactionsResponseDto.ReactToFeed> reactToFeed (
            @PathVariable Long feedId,
            @RequestBody FeedReactionsRequestDto.ReactToFeed request) {

        UUID userId = securityUtil.getCurrentUserId();
        FeedReactions feedReactions = feedReactionsService.reactToFeed(feedId, userId, request);

        //리턴값이 null이면 피드에 이미 반응이 존재했고, 그 반응을 삭제했다는 뜻
        if(feedReactions == null) {
            return ApiResponse.onSuccess(null);
        }
        //feedReactions가 null이 아니면 피드에 반응 생성
        return ApiResponse.onSuccess(FeedReactionsConverter.toReactToFeedDto(feedReactions));
    }
}
