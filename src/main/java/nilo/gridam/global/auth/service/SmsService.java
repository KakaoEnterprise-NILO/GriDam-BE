package nilo.gridam.global.auth.service;

import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;

public interface SmsService {
    UserResponseDto.SmsAuth sendSms(UserRequestDto.SmsAuth request);

    UserResponseDto.SmsVerify verifyCode(UserRequestDto.SmsVerify request);
}
