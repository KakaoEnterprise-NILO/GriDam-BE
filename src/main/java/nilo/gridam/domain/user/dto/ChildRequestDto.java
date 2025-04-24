package nilo.gridam.domain.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;
import nilo.gridam.domain.enums.Gender;

@Builder
@Data
@NoArgsConstructor
public class ChildRequestDto {

    @Schema(description = "부모 회원가입 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ChildSignUp {
        @Schema(description = "가족 코드")
        @Pattern(regexp = "^$|^[A-Za-z0-9]{6}$", message = "가족 코드는 6자리 영문 대,소문자와 숫자로 이루어져야 합니다.")
        private String familyCode;

        @Schema(description = "좋아하는 색")
        @NotEmpty(message = "좋아하는 색을 입력해주세요")
        @Size(max = 20, message = "좋아하는 색은 20자 이내로 입력해주세요.")
        private String color;

        @Schema(description = "좋아하는 동물")
        @NotEmpty(message = "좋아하는 동물을 입력해주세요")
        @Size(max = 20, message = "좋아하는 동물은 20자 이내로 입력해주세요.")
        private String animal;

        @Schema(description = "좋아하는 취미")
        @NotEmpty(message = "좋아하는 취미를 입력해주세요")
        @Size(max = 20, message = "좋아하는 취미는 20자 이내로 입력해주세요.")
        private String hobby;

        @Schema(description = "이름")
        @NotEmpty(message = "이름을 입력해주세요")
        @Size(max = 50, message = "이름은 10자 이내로 입력해주세요.")
        private String name;

        @Schema(description = "나이")
        @NotNull(message = "나이를 입력해주세요")
        @Min(value = 1, message = "나이는 1세 이상이어야 합니다.")
        @Max(value = 99, message = "나이는 99세 이하여야 합니다.")
        private Integer age;

        @Schema(description = "성별")
        @NotNull(message = "성별을 입력해주세요")
        private Gender gender;
    }
}
