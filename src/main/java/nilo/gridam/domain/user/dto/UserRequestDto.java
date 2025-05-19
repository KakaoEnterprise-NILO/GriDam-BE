package nilo.gridam.domain.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.UUID;

@Builder
@Data
@NoArgsConstructor
public class UserRequestDto {

    @Schema(description = "회원가입 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SignUp {
        @Schema(description = "로그인 id")
        @NotEmpty(message = "로그인 아이디를 입력해주세요")
        @Size(max = 20, message = "아이디는 20자 이내로 입력해주세요.")
        private String loginId;

        @Schema(description = "로그인 pw")
        @NotEmpty(message = "비밀번호를 입력해주세요")
        @Pattern(regexp="(?=.*[0-9])(?=.*[a-zA-Z])(?=.*\\W)(?=\\S+$).{8,20}",
                message = "비밀번호는 영문 대,소문자와 숫자, 특수기호가 적어도 1개 이상씩 포함된 8자 ~ 20자의 비밀번호여야 합니다.")
        private String password;

        @Schema(description = "검증용 pw")
        @NotEmpty(message = "비밀번호를 입력해주세요")
        private String checkPassword;

        @Schema(description = "닉네임")
        @NotEmpty(message = "닉네임을 입력해주세요")
        @Size(max = 50, message = "닉네임은 10자 이내로 입력해주세요.")
        private String nickname;

        @Schema(description = "전화번호")
        @NotEmpty(message = "전화번호를 입력해주세요")
        @Pattern(regexp = "^\\d{3}-\\d{3,4}-\\d{4}$", message = "전화번호 형식이 올바르지 않습니다. (예: 010-1234-5678)")
        private String phoneNum;

        @Schema(description = "인증 여부")
        private boolean isAuth;
    }

    @Schema(description = "SMS 인증 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SmsAuth {
        @Schema(description = "전화번호")
        @NotEmpty(message = "전화번호를 입력해주세요")
        @Pattern(regexp = "^\\d{3}-\\d{3,4}-\\d{4}$", message = "전화번호 형식이 올바르지 않습니다. (예: 010-1234-5678)")
        private String phoneNum;
    }

    @Schema(description = "SMS 인증 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SmsVerify {
        @Schema(description = "전화번호")
        @NotEmpty(message = "전화번호를 입력해주세요")
        @Pattern(regexp = "^\\d{3}-\\d{3,4}-\\d{4}$", message = "전화번호 형식이 올바르지 않습니다. (예: 010-1234-5678)")
        private String phoneNum;
        @NotEmpty(message = "인증번호를 입력해주세요")
        private String certificationCode;
    }

    @Schema(description = "로그인 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Login {
        @Schema(description = "로그인 id")
        @NotEmpty(message = "로그인 아이디를 입력해주세요")
        @Size(max = 20, message = "아이디는 20자 이내로 입력해주세요.")
        private String loginId;

        @Schema(description = "로그인 pw")
        @NotEmpty(message = "비밀번호를 입력해주세요")
        @Size(min = 8, max = 20, message = "비밀번호는 10자 이내로 입력해주세요.")
        private String password;
    }

    @Schema(description = "로그아웃 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Logout {
        @Schema(description = "accessToken")
        private String accessToken;
    }

    @Schema(description = "팔로우 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Follow {
        @Schema(description = "팔로우 할 유저의 id")
        private UUID targetId;
    }

    @Schema(description = "닉네임 수정 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateNickname {
        @Schema(description = "수정할 닉네임")
        @Size(min = 2, max = 50, message = "닉네임은 2자 이상 20자 이내로 입력해주세요.")
        private String nickname;
    }

    @Schema(description = "비밀번호 수정 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdatePassword {
        @Schema(description = "기존 pw")
        @NotEmpty(message = "기존 비밀번호를 입력해주세요")
        @Pattern(regexp="(?=.*[0-9])(?=.*[a-zA-Z])(?=.*\\W)(?=\\S+$).{8,20}",
                message = "비밀번호는 영문 대,소문자와 숫자, 특수기호가 적어도 1개 이상씩 포함된 8자 ~ 20자의 비밀번호여야 합니다.")
        private String password;

        @Schema(description = "수정할 pw")
        @NotEmpty(message = "변경할 비밀번호를 입력해주세요")
        @Pattern(regexp="(?=.*[0-9])(?=.*[a-zA-Z])(?=.*\\W)(?=\\S+$).{8,20}",
                message = "비밀번호는 영문 대,소문자와 숫자, 특수기호가 적어도 1개 이상씩 포함된 8자 ~ 20자의 비밀번호여야 합니다.")
        private String changedPassword;

        @Schema(description = "검증용 pw")
        @NotEmpty(message = "변경할 비밀번호를 입력해주세요")
        private String checkPassword;
    }
}
