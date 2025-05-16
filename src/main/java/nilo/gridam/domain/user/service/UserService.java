package nilo.gridam.domain.user.service;

import nilo.gridam.domain.user.dto.UserResponseDto;

import java.util.UUID;

public interface UserService {

    UserResponseDto.Follow follow(UUID userId, UUID targetId);

    String unfollow(UUID userId, UUID targetId);

    UserResponseDto.FollowList getFollowList(UUID userId, Long cursor, int size);

    UserResponseDto.UpdateNickname updateNickname(UUID userId, String nickname);

    UserResponseDto.UpdatePassword updatePassword(UUID userId, String password);

    UserResponseDto.MyPage getMyPage(UUID userId);
}
