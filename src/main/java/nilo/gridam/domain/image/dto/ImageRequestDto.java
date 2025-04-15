package nilo.gridam.domain.image.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import nilo.gridam.domain.enums.EntityType;

@Builder
@Data
@NoArgsConstructor
public class ImageRequestDto {
    @Schema(description = "이미지 업로드 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ImageUpload {
        @Schema(description = "엔티티 id")
        private Long entityId;

        @Schema(description = "엔티티 type")
        private EntityType entityType;

        //@Schema(description = "이미지 url")
        //@NotEmpty(message = "이미지 url을 입력해주세요")
        //private String url;
    }
}