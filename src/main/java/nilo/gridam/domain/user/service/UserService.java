package nilo.gridam.domain.user.service;

import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

public interface UserService {

    UserResponseDto.Follow follow(UUID userId, UUID targetId);

    String unfollow(UUID userId, UUID targetId);

    UserResponseDto.FollowList getFollowList(UUID userId, Long cursor, int size);

    UserResponseDto.UpdateProfileImage updateProfileImage(UUID userId, MultipartFile image) throws IOException;

    UserResponseDto.UpdateNickname updateNickname(UUID userId, String nickname);

    UserResponseDto.UpdatePassword updatePassword(UUID userId, UserRequestDto.UpdatePassword request);

    UserResponseDto.MyPage getMyPage(UUID userId);

    UserResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size);
}
