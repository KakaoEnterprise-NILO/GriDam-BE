package nilo.gridam.domain.user.dto;

import lombok.*;
import nilo.gridam.domain.enums.NoticeType;
import org.aspectj.weaver.ast.Not;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class UserResponseDto {

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class SignUp {
        private UUID id;
        private String loginId;
        private String password;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class SmsAuth {
        private String phoneNum;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class SmsVerify {
        private boolean isAuth;
    }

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

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class UpdateProfileImage {
        private UUID userId;
        private String profileImgUrl;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class UpdateNickname {
        private UUID userId;
        private String changedNickname;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class UpdatePassword {
        private UUID userId;
        private String changedPassword;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class MyPage {
        private UUID userId;
        private String profileImgUrl;
        private String userName;
        private LocalDate createdAt;
        private int diaryCount;
        private int followerCount;
    }

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class NotiList {
        private List<Noti> notiList;
        private Long nextCursor;
        private boolean hasNext;

        @Getter
        @AllArgsConstructor
        @NoArgsConstructor
        @Builder
        public static class Noti {
            private Long id;
            private Long entityId;
            private NoticeType noticeType;
            private String title;
            private String message;
            private boolean checked;
        }
    }
}
