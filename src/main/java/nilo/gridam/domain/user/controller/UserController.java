package nilo.gridam.domain.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.service.UserService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/user")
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
}
