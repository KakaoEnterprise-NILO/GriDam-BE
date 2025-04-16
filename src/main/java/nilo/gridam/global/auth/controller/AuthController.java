package nilo.gridam.global.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.dto.ChildRequestDto;
import nilo.gridam.domain.user.dto.ChildResponseDto;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.code.AuthErrorStatus;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.service.AuthService;
import nilo.gridam.global.auth.service.SmsService;
import nilo.gridam.global.base.ApiResponse;
import nilo.gridam.global.exception.code.status.GlobalErrorStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final SmsService smsService;

    @PostMapping("/signup/parent")
    @Operation(summary = "부모 회원가입 API", description = "부모로 회원가입 진행")
    public ApiResponse<UserResponseDto.SignUp> signUp(@RequestBody @Valid UserRequestDto.ParentSignUp request) {
        return ApiResponse.onSuccess(authService.parentSignUp(request));
    }

    @PostMapping("/signup/child")
    @Operation(summary = "아이 회원가입 API", description = "아이로 회원가입 진행")
    public ApiResponse<ChildResponseDto.SignUp> verifyCode(@RequestBody @Valid ChildRequestDto.ChildSignUp request){
        return ApiResponse.onSuccess(authService.childSignUp(request));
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

    @PostMapping("/sms/send")
    @Operation(summary = "인증 문자 전송 API", description = "해당 번호로 인증 문자를 전송합니다.")
    public ApiResponse<UserResponseDto.SmsAuth> sendSMS(@RequestBody @Valid UserRequestDto.SmsAuth request){
        return ApiResponse.onSuccess(smsService.sendSms(request));
    }

    @PostMapping("/sms/verify")
    @Operation(summary = "인증 문자 검증 API", description = "해당 번호로 받은 인증 문자를 검증합니다.")
    public ApiResponse<UserResponseDto.SmsVerify> verifyCode(@RequestBody @Valid UserRequestDto.SmsVerify request){
        return ApiResponse.onSuccess(smsService.verifyCode(request));
    }
}