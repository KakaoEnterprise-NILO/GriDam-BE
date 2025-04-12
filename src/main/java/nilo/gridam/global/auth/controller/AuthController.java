package nilo.gridam.global.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.service.AuthService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    @Operation(summary = "부모 회원가입 API", description = "부모로 회원가입 진행")
    public ApiResponse<UserResponseDto.SignUp> signUp(@RequestBody @Valid UserRequestDto.ParentSignUp request) {
        return ApiResponse.onSuccess(authService.parentSignUp(request));
    }

    @PostMapping("/login")
    @Operation(summary = "로그인 API", description = "jwt 기본 로그인")
    public ApiResponse<JwtToken> login(@RequestBody @Valid UserRequestDto.Login request) {
        return ApiResponse.onSuccess(authService.login(request));
    }

    @PostMapping("/reissue")
    @Operation(summary = "토큰 재생성 API", description = "jwt 토큰 재생성")
    public ApiResponse<JwtToken> reissue(@RequestBody TokenRequestDto request) {
        return ApiResponse.onSuccess(authService.reissue(request));
    }

    @PostMapping("/logout")
    @Operation(summary = "로그아웃 API", description = "jwt 로그아웃")
    public ApiResponse<String> logout(@RequestBody @Valid UserRequestDto.Logout request) {
        return ApiResponse.onSuccess(authService.logout(request));
    }
}