package nilo.gridam.domain.user.dto;

import lombok.*;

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
}
