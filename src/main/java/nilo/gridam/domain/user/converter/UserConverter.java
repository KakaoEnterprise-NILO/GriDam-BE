package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.global.auth.util.KakaoUtil;
import nilo.gridam.global.auth.util.NaverUtil;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserConverter {

    public static UserResponseDto.SignUp toSignUpDto(User user) {
        return UserResponseDto.SignUp.builder()
                .id(user.getId())
                .loginId(user.getLoginId())
                .password(user.getPassword())
                .build();
    }

    public static User toUser(UserRequestDto.SignUp request, PasswordEncoder passwordEncoder) {
        return User.builder()
                .loginId(request.getLoginId())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .phoneNum(request.getPhoneNum())
                .build();
    }

    public static User toUserByNaver(NaverUtil.NaverProfile profile){
        return User.builder()
                .socialType(SocialType.NAVER)
                .socialKey(profile.getId())
                .loginId("naver_" + profile.getId())
                .name(profile.getName())
                .password("") // 소셜 로그인은 비밀번호 불필요
                .phoneNum(profile.getPhoneNum())
                .build();
    }

    public static User toUserByKakao(KakaoUtil.KakaoProfile profile){
        return User.builder()
                .socialType(SocialType.KAKAO)
                .socialKey(profile.getId())
                .loginId("kakao_" + profile.getId())
                .name(profile.getNickname())
                .password("")
                .build();
    }

    public static UsernamePasswordAuthenticationToken toAuthentication(UserRequestDto.Login request) {
        return new UsernamePasswordAuthenticationToken(request.getLoginId(), request.getPassword());
    }

    public static UserResponseDto.SmsAuth toSmsAuthDto(UserRequestDto.SmsAuth request) {
        return UserResponseDto.SmsAuth.builder()
                .phoneNum(request.getPhoneNum())
                .build();
    }

    public static UserResponseDto.SmsVerify toSmsVerifyDto(boolean isAuth) {
        return UserResponseDto.SmsVerify.builder()
                .isAuth(isAuth)
                .build();
    }
}
