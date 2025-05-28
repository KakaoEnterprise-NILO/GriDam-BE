package nilo.gridam.domain.user.dto;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class FollowResponseDto {

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class Follow {
        private Long followId;
        private String targetName;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class FollowList {
        private Profile profile;
        private List<FollowInfo> followList;
        private Long nextCursor;
        private boolean hasNext;

        @Getter
        @AllArgsConstructor
        @NoArgsConstructor
        @Builder
        public static class Profile {
            private String profileImgUrl;
            private String userName;
            private String introduction;
            private int followingCount;
            private int followerCount;
        }

        @Getter
        @AllArgsConstructor
        @NoArgsConstructor
        @Builder
        public static class FollowInfo {
            private UUID userId;
            private String profileImgUrl;
            private String userName;
        }
    }
}
