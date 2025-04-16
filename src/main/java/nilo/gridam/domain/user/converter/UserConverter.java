package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Family;
import nilo.gridam.domain.user.entity.User;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserConverter {

    public static UserResponseDto.SignUp toSignUpDto(User user) {
        return UserResponseDto.SignUp.builder()
                .id(user.getId())
                .userID(user.getUserID())
                .password(user.getPassword())
                .familyCode(user.getFamily().getCode())
                .build();
    }

    public static User toUser(UserRequestDto.ParentSignUp request, Family family, PasswordEncoder passwordEncoder) {
        return User.builder()
                .userID(request.getUserID())
                .family(family)
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .phoneNum(request.getPhoneNum())
                .build();
    }

    public static UsernamePasswordAuthenticationToken toAuthentication(UserRequestDto.Login request) {
        return new UsernamePasswordAuthenticationToken(request.getUserID(), request.getPassword());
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
