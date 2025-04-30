package nilo.gridam.domain.avatar.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
public class AvatarResponseDto {

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class GenerateAvatar {
        private String imageUrl;
        private String avatarName;
    }
}
