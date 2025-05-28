package nilo.gridam.domain.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.dto.FollowResponseDto;
import nilo.gridam.domain.user.service.FollowService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/follows")
@RequiredArgsConstructor
public class FollowController {

    private final SecurityUtil securityUtil;
    private final FollowService followService;

    @PostMapping("/{toUserId}")
    @Operation(summary = "팔로잉 API", description = "대상 유저를 팔로우하는 API 입니다.")
    public ApiResponse<FollowResponseDto.Follow> follow(@PathVariable UUID toUserId) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(followService.follow(userId, toUserId));
    }

    @DeleteMapping("/{toUserId}")
    @Operation(summary = "팔로우 해제 API", description = "팔로우한 대상을 팔로우 해제하는 API 입니다.")
    public ApiResponse<String> unfollow(@PathVariable UUID toUserId) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(followService.unfollow(userId, toUserId));
    }

    @GetMapping("/following")
    @Operation(summary = "팔로잉 목록 조회 API", description = "내가 팔로우 한 유저 목록 페이지를 조회하는 API 입니다.")
    public ApiResponse<FollowResponseDto.FollowList> getFollowingList(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "8") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(followService.getFollowingList(userId, cursor, size));
    }

    @GetMapping("/follower")
    @Operation(summary = "팔로워 목록 조회 API", description = "나에게 팔로우 한 유저 목록 페이지를 조회하는 API 입니다.")
    public ApiResponse<FollowResponseDto.FollowList> getFollowerList(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "8") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(followService.getFollowerList(userId, cursor, size));
    }
}
