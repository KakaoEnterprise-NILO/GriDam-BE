package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.global.auth.util.SocialUtil;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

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
                .name(request.getName())
                .phoneNum(request.getPhoneNum())
                .build();
    }

    public static User toUserBySocial(SocialType socialType, SocialUtil.SocialProfile profile){
        return User.builder()
                .socialType(socialType)
                .socialKey(profile.getId())
                .loginId(socialType + "_" + profile.getId())
                .name(profile.getName())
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

    public static Follow toFollow(User user, User target) {
        return Follow.builder()
                .user(user)
                .target(target)
                .build();
    }

    public static UserResponseDto.Follow toFollowDto(Long followId, User target) {
        return UserResponseDto.Follow.builder()
                .followId(followId)
                .targetName(target.getName())
                .build();
    }

    public static UserResponseDto.FollowList.Profile toProfileDto(User user, int followerCount, int followingCount) {
        return UserResponseDto.FollowList.Profile.builder()
                .profileImgUrl(user.getProfile_image_url())
                .userName(user.getName())
                .followerCount(followerCount)
                .followingCount(followingCount)
                .build();
    }

    public static UserResponseDto.FollowList toFollowListDto(
            UserResponseDto.FollowList.Profile profile,
            List<UserResponseDto.FollowList.FollowInfo> followList,
            Long nextCursor,
            boolean hasNext) {
        return UserResponseDto.FollowList.builder()
                .profile(profile)
                .followList(followList)
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();
    }
}
