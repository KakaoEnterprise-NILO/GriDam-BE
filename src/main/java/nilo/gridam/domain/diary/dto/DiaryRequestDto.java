package nilo.gridam.domain.diary.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@Data
@Builder
public class DiaryRequestDto {
    @Schema(description = "일기 작성 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateDiary {

        @Schema(example = "일기 제목")
        @NotEmpty
        @Size(max = 50)
        private String title;

        @Schema(example = "일기 내용")
        @NotEmpty
        @Size(max = 1000)
        private String content;
    }
} 