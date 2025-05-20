package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.Notification;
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

    public static Follow toFollow(User user, User target) {
        return Follow.builder()
                .user(user)
                .target(target)
                .build();
    }

    public static UserResponseDto.Follow toFollowDto(Long followId, User target) {
        return UserResponseDto.Follow.builder()
                .followId(followId)
                .targetName(target.getNickname())
                .build();
    }

    public static UserResponseDto.FollowList.Profile toProfileDto(User user, int followerCount, int followingCount) {
        return UserResponseDto.FollowList.Profile.builder()
                .profileImgUrl(user.getProfileImageUrl())
                .userName(user.getNickname())
                .followerCount(followerCount)
                .followingCount(followingCount)
                .build();
    }

    public static List<UserResponseDto.FollowList.FollowInfo> toFollowInfoListDto(Slice<Follow> follows) {
        return follows.getContent().stream()
                .map(UserConverter::toFollowInfo)
                .toList();
    }

    private static UserResponseDto.FollowList.FollowInfo toFollowInfo(Follow follow) {
        return UserResponseDto.FollowList.FollowInfo.builder()
                .userId(follow.getTarget().getId())
                .profileImgUrl(follow.getTarget().getProfileImageUrl())
                .userName(follow.getTarget().getNickname())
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

    public static UserResponseDto.NotiList toNotiListDto(Slice<Notification> notifications, Long nextCursor, boolean hasNext) {
        return UserResponseDto.NotiList.builder()
                .notiList(toNotiList(notifications))
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();
    }

    private static List<UserResponseDto.NotiList.Noti> toNotiList(Slice<Notification> notifications) {
        return notifications.getContent().stream()
                .map(UserConverter::toNotiDto)
                .toList();
    }

    private static UserResponseDto.NotiList.Noti toNotiDto(Notification notification) {
        return UserResponseDto.NotiList.Noti.builder()
                .id(notification.getId())
                .noticeType(notification.getNoticeType())
                .entityId(notification.getEntityId())
                .message(notification.getMessage())
                .checked(notification.isChecked())
                .build();
    }
}
