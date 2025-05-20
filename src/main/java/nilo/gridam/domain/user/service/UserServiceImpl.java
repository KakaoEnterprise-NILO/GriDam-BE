package nilo.gridam.domain.user.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import nilo.gridam.domain.image.service.ImageService;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.UserConverter;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.Notification;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.FollowRepository;
import nilo.gridam.domain.user.repository.NotificationRepository;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.data.domain.Slice;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    private final PasswordEncoder passwordEncoder;
    private final DiaryRepository diaryRepository;
    private final ImageService imageService;
    private final NotificationRepository notificationRepository;

    @Override
    public UserResponseDto.Follow follow(UUID userId, UUID targetId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        User target = userRepository.findById(targetId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        if(user==target) {
            throw new RestApiException(UserErrorStatus.SELF_FOLLOW);
        }

        if(followRepository.existsByUserIdAndTargetId(user.getId(), target.getId())) {
            throw new RestApiException(UserErrorStatus.ALREADY_FOLLOW);
        }

        Follow follow = UserConverter.toFollow(user, target);

        followRepository.save(follow);

        return UserConverter.toFollowDto(follow.getId(), target);
    }

    @Override
    public String unfollow(UUID userId, UUID targetId) {

        Follow follow = followRepository.findByUserIdAndTargetId(userId, targetId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.FOLLOW_NOT_FOUND));

        followRepository.delete(follow);

        return "팔로우가 해제되었습니다.";
    }

    @Override
    public UserResponseDto.FollowList getFollowList(UUID userId, Long cursor, int size) {
        // 1. 사용자 프로필 정보 조회
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 2. 팔로워/팔로잉 수 조회
        int followerCount = followRepository.countByTargetId(userId);
        int followingCount = followRepository.countByUserId(userId);

        // 3. 프로필 정보 DTO 생성
        UserResponseDto.FollowList.Profile profile = UserConverter.toProfileDto(user, followerCount, followingCount);

        // 4. 무한 스크롤 기반 팔로잉 목록 조회
        Slice<Follow> follows = followRepository.findFollowsByUserId(userId, cursor, size);

        // 5. DTO 변환
        List<UserResponseDto.FollowList.FollowInfo> followInfoList = UserConverter.toFollowInfoListDto(follows);

        // 6. 다음 커서 계산
        Long nextCursor = follows.hasNext() ? follows.getContent().get(follows.getContent().size() - 1).getId() : null;

        return UserConverter.toFollowListDto(profile, followInfoList, nextCursor, follows.hasNext());
    }

    @Override
    public UserResponseDto.UpdateProfileImage updateProfileImage(UUID userId, MultipartFile image) throws IOException {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        String userProfileImageUrl = imageService.uploadUserProfileImage(image);

        user.setProfileImageUrl(userProfileImageUrl);

        return UserConverter.toUpdateProfileImageDto(user);
    }

    @Override
    public UserResponseDto.UpdateNickname updateNickname(UUID userId, String nickname) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        user.setNickname(nickname);

        return UserConverter.toUpdateNicknameDto(user);
    }

    @Override
    public UserResponseDto.UpdatePassword updatePassword(UUID userId, UserRequestDto.UpdatePassword request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RestApiException(UserErrorStatus.PASSWORD_WRONG);
        }

        // 기존 비밀번호와 같은지 검사
        if (passwordEncoder.matches(request.getChangedPassword(), user.getPassword())) {
            throw new RestApiException(UserErrorStatus.PASSWORD_SAME_AS_BEFORE);
        }

        String encodedPassword = passwordEncoder.encode(request.getChangedPassword());
        user.setPassword(encodedPassword);

        return UserConverter.toUpdatePasswordDto(user, request.getChangedPassword());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto.MyPage getMyPage(UUID userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 1. 다이어리 수 조회
        int diaryCount = diaryRepository.countByUserId(userId);

        // 2. 팔로워 수 조회
        int followerCount = followRepository.countByTargetId(userId);

        return UserConverter.toMyPageDto(user, diaryCount, followerCount);
    }

    @Override
    public UserResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size) {

        // 최근 알림 조회
        Slice<Notification> notifications = notificationRepository.findRecentNotificationsByUserId(userId, cursor, size);

        // 다음 커서 계산
        Long nextCursor = notifications.hasNext() ? notifications.getContent().get(notifications.getContent().size() - 1).getId() : null;

        // 최근 알림 DTO 변환
        return UserConverter.toNotiListDto(notifications, nextCursor, notifications.hasNext());
    }
}
