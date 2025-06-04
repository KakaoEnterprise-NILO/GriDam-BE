package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.global.auth.util.SocialUtil;
import org.springframework.data.domain.Slice;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;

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
                .nickname(request.getNickname())
                .phoneNum(request.getPhoneNum())
                .build();
    }

    public static User toUserBySocial(SocialType socialType, SocialUtil.SocialProfile profile){
        return User.builder()
                .socialType(socialType)
                .socialKey(profile.getId())
                .loginId(socialType + "_" + profile.getId())
                .nickname(profile.getNickname())
                .password("") // 소셜 로그인은 비밀번호 불필요
                .phoneNum(profile.getPhoneNum())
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

    public static UserResponseDto.UpdateProfileImage toUpdateProfileImageDto(User user) {
        return UserResponseDto.UpdateProfileImage.builder()
                .userId(user.getId())
                .profileImgUrl(user.getProfileImageUrl())
                .build();
    }

    public static UserResponseDto.UpdateNickname toUpdateNicknameDto(User user) {
        return UserResponseDto.UpdateNickname.builder()
                .userId(user.getId())
                .changedNickname(user.getNickname())
                .build();
    }

    public static UserResponseDto.UpdatePassword toUpdatePasswordDto(User user, String password) {
        return UserResponseDto.UpdatePassword.builder()
                .userId(user.getId())
                .changedPassword(password)
                .build();
    }

    public static UserResponseDto.MyPage toMyPageDto(User user, int diaryCount, int followerCount) {
        return UserResponseDto.MyPage.builder()
                .userId(user.getId())
                .profileImgUrl(user.getProfileImageUrl())
                .userName(user.getNickname())
                .createdAt(LocalDate.from(user.getCreatedAt()))
                .diaryCount(diaryCount)
                .followerCount(followerCount)
                .build();
    }

    public static UserResponseDto.Profile toProfileDto(User user, int diaryCount, int followingCount, int followerCount) {
        return UserResponseDto.Profile.builder()
                .userId(user.getId())
                .profileImgUrl(user.getProfileImageUrl())
                .userName(user.getNickname())
                .introduction(user.getIntroduction())
                .diaryCount(diaryCount)
                .followingCount(followingCount)
                .followerCount(followerCount)
                .build();
    }
}
