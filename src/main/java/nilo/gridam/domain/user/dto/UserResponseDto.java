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
        private String userID;
        private String password;
    }
}
