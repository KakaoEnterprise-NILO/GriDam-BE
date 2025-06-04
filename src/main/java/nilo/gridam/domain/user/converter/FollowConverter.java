package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.enums.FollowType;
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

    public static List<FollowResponseDto.FollowList.FollowInfo> toFollowInfoListDto(Slice<Follow> follows, FollowType type) {
        return follows.getContent().stream()
                .map(follow -> toFollowInfo(follow, type))
                .toList();
    }

    private static FollowResponseDto.FollowList.FollowInfo toFollowInfo(Follow follow, FollowType type) {
        User user = type == FollowType.FOLLOWING ? follow.getTarget() : follow.getUser();
        return FollowResponseDto.FollowList.FollowInfo.builder()
                .userId(user.getId())
                .profileImgUrl(user.getProfileImageUrl())
                .userName(user.getNickname())
                .build();
    }

    public static FollowResponseDto.FollowList toFollowListDto(
            List<FollowResponseDto.FollowList.FollowInfo> followList,
            Long nextCursor,
            boolean hasNext) {
        return FollowResponseDto.FollowList.builder()
                .followList(followList)
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();
    }
}
