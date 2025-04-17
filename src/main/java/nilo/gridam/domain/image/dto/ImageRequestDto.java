package nilo.gridam.domain.image.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import nilo.gridam.domain.enums.EntityType;
import org.springframework.web.multipart.MultipartFile;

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
        private String entityId;

        @Schema(description = "엔티티 type")
        private EntityType entityType;

        //@Schema(description = "이미지 url")
        //@NotEmpty(message = "이미지 url을 입력해주세요")
        //private String url;
    }

    @Getter
    @Setter
    public static class ImageUploadForm {
        private MultipartFile file;
        private String entityId;
        private EntityType entityType;
    }
}