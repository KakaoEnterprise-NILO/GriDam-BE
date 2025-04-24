package nilo.gridam.domain.avatar.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Builder
@Data
@NoArgsConstructor
public class AvatarRequestDto {

    @Schema(description = "아바타 생성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GenerateAvatar {
        private String color;
        private String animal;
        private String hobby;
    }
}
