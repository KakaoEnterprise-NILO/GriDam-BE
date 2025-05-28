package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.user.dto.FollowResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.domain.Slice;

import java.util.List;

public class FollowConverter {
    public static Follow toFollow(User user, User target) {
        return Follow.builder()
                .user(user)
                .target(target)
                .build();
    }

    public static FollowResponseDto.Follow toFollowDto(Long followId, User target) {
        return FollowResponseDto.Follow.builder()
                .followId(followId)
                .targetName(target.getNickname())
                .build();
    }

    public static FollowResponseDto.FollowList.Profile toProfileDto(User user, int followerCount, int followingCount) {
        return FollowResponseDto.FollowList.Profile.builder()
                .profileImgUrl(user.getProfileImageUrl())
                .userName(user.getNickname())
                .followerCount(followerCount)
                .followingCount(followingCount)
                .build();
    }

    public static List<FollowResponseDto.FollowList.FollowInfo> toFollowInfoListDto(Slice<Follow> follows) {
        return follows.getContent().stream()
                .map(FollowConverter::toFollowInfo)
                .toList();
    }

    private static FollowResponseDto.FollowList.FollowInfo toFollowInfo(Follow follow) {
        return FollowResponseDto.FollowList.FollowInfo.builder()
                .userId(follow.getTarget().getId())
                .profileImgUrl(follow.getTarget().getProfileImageUrl())
                .userName(follow.getTarget().getNickname())
                .build();
    }

    public static FollowResponseDto.FollowList toFollowListDto(
            FollowResponseDto.FollowList.Profile profile,
            List<FollowResponseDto.FollowList.FollowInfo> followList,
            Long nextCursor,
            boolean hasNext) {
        return FollowResponseDto.FollowList.builder()
                .profile(profile)
                .followList(followList)
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();
    }
}
