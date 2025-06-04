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

    @GetMapping("/profile")
    @Operation(summary = "내 프로필 조회 API", description = "내 프로필 정보를 조회하는 API 입니다.")
    public ApiResponse<UserResponseDto.Profile> getMyProfile() {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(userService.getProfile(userId));
    }

    @GetMapping("/profile/{toUserId}")
    @Operation(summary = "상대 프로필 조회 API", description = "상대의 프로필 정보를 조회하는 API 입니다.")
    public ApiResponse<UserResponseDto.Profile> getUserProfile(@PathVariable UUID toUserId) {
        return ApiResponse.onSuccess(userService.getProfile(toUserId));
    }
}
