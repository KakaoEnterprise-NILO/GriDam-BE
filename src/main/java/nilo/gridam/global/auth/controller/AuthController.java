package nilo.gridam.global.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.service.AuthService;
import nilo.gridam.global.auth.service.SmsService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final SmsService smsService;

    @PostMapping("/signup")
    @Operation(summary = "회원가입 API", description = "jwt 기본 회원가입")
    public ApiResponse<UserResponseDto.SignUp> signUp(@RequestBody @Valid UserRequestDto.SignUp request) {
        return ApiResponse.onSuccess(authService.signUp(request));
    }

    @PostMapping("/login")
    @Operation(summary = "로그인 API", description = "jwt 기본 로그인")
    public ApiResponse<JwtToken> login(@RequestBody @Valid UserRequestDto.Login request) {
        return ApiResponse.onSuccess(authService.login(request));
    }

    @GetMapping("login/uri/naver")
    @Operation(summary = "네이버 로그인 Uri 조회 API", description = "네이버 소셜 로그인에 필요한 주소 및 state를 불러옵니다")
    public String getNaverLoginUri() {
        return (authService.getLoginUri(SocialType.NAVER));
    }

    @GetMapping("/login/naver")
    @Operation(summary = "네이버 로그인 API", description = "네이버 소셜 로그인 API 입니다")
    public ApiResponse<JwtToken> loginByNaver(@RequestParam(name = "code") String code,
                                              @RequestParam(name = "state") String state) {
        return ApiResponse.onSuccess(authService.loginBySocial(SocialType.NAVER, code, state));
    }

    @GetMapping("login/uri/kakao")
    @Operation(summary = "카카오 로그인 Uri 조회 API", description = "카카오 소셜 로그인에 필요한 주소 및 state를 불러옵니다")
    public String getKakaoLoginUri() {
        return (authService.getLoginUri(SocialType.KAKAO));
    }

    @GetMapping("/login/kakao")
    @Operation(summary = "카카오 로그인 API", description = "카카오 소셜 로그인 API 입니다")
    public ApiResponse<JwtToken> loginByKakao(@RequestParam(name = "code") String code,
                                              @RequestParam(name = "state") String state) {
        return ApiResponse.onSuccess(authService.loginBySocial(SocialType.KAKAO, code, state));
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