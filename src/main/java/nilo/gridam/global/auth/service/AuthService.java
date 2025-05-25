package nilo.gridam.global.auth.service;

import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;

public interface AuthService {
    UserResponseDto.SignUp signUp(UserRequestDto.SignUp request);

    JwtToken login(UserRequestDto.Login request);

    String getLoginUri(SocialType socialType);

    JwtToken loginBySocial(SocialType socialType, String code, String state);

    JwtToken reissue(TokenRequestDto request);

    String logout(UserRequestDto.Logout request);
}
