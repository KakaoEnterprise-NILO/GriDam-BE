package nilo.gridam.domain.user.service;

import nilo.gridam.domain.user.dto.FollowResponseDto;

import java.util.UUID;

public interface FollowService {

    FollowResponseDto.Follow follow(UUID userId, UUID toUserId);

    String unfollow(UUID userId, UUID toUserId);

    FollowResponseDto.FollowList getFollowingList(UUID userId, Long cursor, int size);

    FollowResponseDto.FollowList getFollowerList(UUID userId, Long cursor, int size);
}
