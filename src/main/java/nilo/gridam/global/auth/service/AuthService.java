package nilo.gridam.global.auth.service;

import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;

public interface AuthService {
    UserResponseDto.SignUp signUp(UserRequestDto.SignUp request);

    JwtToken login(UserRequestDto.Login request);

    String getNaverLoginUri();

    JwtToken loginByNaver(String code, String state);

    String getKakaoLoginUri();

    JwtToken loginByKakao(String code, String state);

    JwtToken reissue(TokenRequestDto request);

    String logout(UserRequestDto.Logout request);
}
