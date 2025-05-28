package nilo.gridam.domain.user.dto;

import lombok.*;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;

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
    public static class Profile {
        private UUID userId;
        private String profileImgUrl;
        private String userName;
        private String introduction;
        private int followingCount;
        private int followerCount;
        private int diaryCount;
    }
}
