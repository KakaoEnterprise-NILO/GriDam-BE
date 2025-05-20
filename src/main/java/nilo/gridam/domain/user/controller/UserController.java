package nilo.gridam.domain.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.service.UserService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final SecurityUtil securityUtil;
    private final UserService userService;

    @PostMapping("/follow")
    @Operation(summary = "팔로잉 API", description = "대상 유저를 팔로우하는 API 입니다.")
    public ApiResponse<UserResponseDto.Follow> follow(@RequestBody @Valid UserRequestDto.Follow request) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.follow(userId, request.getTargetId()));
    }

    @DeleteMapping("/follow")
    @Operation(summary = "팔로우 해제 API", description = "팔로우한 대상을 팔로우 해제하는 API 입니다.")
    public ApiResponse<String> unfollow(@RequestBody @Valid UserRequestDto.Follow request) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.unfollow(userId, request.getTargetId()));
    }

    @GetMapping("/follows")
    @Operation(summary = "친구 목록 조회 API", description = "팔로우 한 유저 목록 페이지를 조회하는 API 입니다.")
    public ApiResponse<UserResponseDto.FollowList> getFollowList(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "8") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.getFollowList(userId, cursor, size));
    }

    @GetMapping("info")
    @Operation(summary = "마이페이지 API", description = "내 정보를 볼 수 있는 마이페이지를 조회하는 API 입니다.")
    public ApiResponse<UserResponseDto.MyPage> getMyPage() {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.getMyPage(userId));
    }

    @PatchMapping(value = "/profile-image", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    @Operation(summary = "이미지 수정 API", description = "사용자의 프로필 사진을 수정하는 API 입니다.")
    public ApiResponse<UserResponseDto.UpdateProfileImage> updateProfileImage(
            @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.updateProfileImage(userId, image));
    }

    @PatchMapping("/nickname")
    @Operation(summary = "닉네임 수정 API", description = "사용자의 닉네임을 수정하는 API 입니다.")
    public ApiResponse<UserResponseDto.UpdateNickname> updateNickname(@RequestBody @Valid UserRequestDto.UpdateNickname request) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.updateNickname(userId, request.getNickname()));
    }

    @PatchMapping("/password")
    @Operation(summary = "비밀번호 수정 API", description = "사용자의 비밀번호를 수정하는 API 입니다.")
    public ApiResponse<UserResponseDto.UpdatePassword> updatePassword(@RequestBody @Valid UserRequestDto.UpdatePassword request) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.updatePassword(userId, request));
    }

    @GetMapping("/notifications/recent")
    @Operation(summary = "최근 알림 조회 API", description = "사용자의 최근 알림을 조회하는 API 입니다.")
    public ApiResponse<UserResponseDto.NotiList> getRecentNotifications(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "3") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.getRecentNotifications(userId, cursor, size));
    }
}
