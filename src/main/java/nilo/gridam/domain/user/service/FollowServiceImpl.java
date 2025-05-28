package nilo.gridam.domain.user.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.FollowType;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.FollowConverter;
import nilo.gridam.domain.user.dto.FollowResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.FollowRepository;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FollowServiceImpl implements FollowService {

    private final UserRepository userRepository;
    private final FollowRepository followRepository;

    @Override
    public FollowResponseDto.Follow follow(UUID userId, UUID toUserId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        User target = userRepository.findById(toUserId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        if(user==target) {
            throw new RestApiException(UserErrorStatus.SELF_FOLLOW);
        }

        if(followRepository.existsByUserIdAndTargetId(user.getId(), target.getId())) {
            throw new RestApiException(UserErrorStatus.ALREADY_FOLLOW);
        }

        Follow follow = FollowConverter.toFollow(user, target);

        followRepository.save(follow);

        return FollowConverter.toFollowDto(follow.getId(), target);
    }

    @Override
    public String unfollow(UUID userId, UUID toUserId) {

        Follow follow = followRepository.findByUserIdAndTargetId(userId, toUserId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.FOLLOW_NOT_FOUND));

        followRepository.delete(follow);

        return "팔로우가 해제되었습니다.";
    }

    @Override
    public FollowResponseDto.FollowList getFollowingList(UUID userId, Long cursor, int size) {
        // 1. 사용자 프로필 정보 조회
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 2. 팔로워/팔로잉 수 조회
        int followerCount = followRepository.countByTargetId(userId);
        int followingCount = followRepository.countByUserId(userId);

        // 3. 프로필 정보 DTO 생성
        FollowResponseDto.FollowList.Profile profile = FollowConverter.toProfileDto(user, followerCount, followingCount);

        // 4. 무한 스크롤 기반 팔로잉 목록 조회
        Slice<Follow> follows = followRepository.findFollowsByUserIdAndFollowType(userId, FollowType.FOLLOWING, cursor, size);

        // 5. DTO 변환
        List<FollowResponseDto.FollowList.FollowInfo> followInfoList = FollowConverter.toFollowInfoListDto(follows);

        // 6. 다음 커서 계산
        Long nextCursor = follows.hasNext() ? follows.getContent().get(follows.getContent().size() - 1).getId() : null;

        return FollowConverter.toFollowListDto(profile, followInfoList, nextCursor, follows.hasNext());
    }

    @Override
    public FollowResponseDto.FollowList getFollowerList(UUID userId, Long cursor, int size) {
        // 1. 사용자 프로필 정보 조회
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 2. 팔로워/팔로잉 수 조회
        int followerCount = followRepository.countByTargetId(userId);
        int followingCount = followRepository.countByUserId(userId);

        // 3. 프로필 정보 DTO 생성
        FollowResponseDto.FollowList.Profile profile = FollowConverter.toProfileDto(user, followerCount, followingCount);

        // 4. 무한 스크롤 기반 팔로워 목록 조회
        Slice<Follow> follows = followRepository.findFollowsByUserIdAndFollowType(userId, FollowType.FOLLOWER, cursor, size);

        // 5. DTO 변환
        List<FollowResponseDto.FollowList.FollowInfo> followInfoList = FollowConverter.toFollowInfoListDto(follows);

        // 6. 다음 커서 계산
        Long nextCursor = follows.hasNext() ? follows.getContent().get(follows.getContent().size() - 1).getId() : null;

        return FollowConverter.toFollowListDto(profile, followInfoList, nextCursor, follows.hasNext());
    }
}
}
