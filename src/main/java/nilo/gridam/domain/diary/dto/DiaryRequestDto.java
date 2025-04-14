package nilo.gridam.domain.diary.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@Data
@Builder
public class DiaryRequestDto {
    @Schema(description = "일기 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Write {
        @Schema(example = "일기 작성자")
        @NotEmpty
        private UUID childId;

        @Schema(example = "이미지의 ID")
        @NotEmpty
        private Long imageId;

        @Schema(example = "일기 내용")
        private String content;
    }
} 