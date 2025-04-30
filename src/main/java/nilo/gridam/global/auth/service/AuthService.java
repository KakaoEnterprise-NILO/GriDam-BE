package nilo.gridam.global.auth.service;

import nilo.gridam.domain.user.dto.ChildRequestDto;
import nilo.gridam.domain.user.dto.ChildResponseDto;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;

public interface AuthService {
    UserResponseDto.SignUp parentSignUp(UserRequestDto.ParentSignUp request);

    ChildResponseDto.SignUp childSignUp(ChildRequestDto.ChildSignUp request);

    JwtToken login(UserRequestDto.Login request);

    JwtToken reissue(TokenRequestDto request);

    String logout(UserRequestDto.Logout request);
}
