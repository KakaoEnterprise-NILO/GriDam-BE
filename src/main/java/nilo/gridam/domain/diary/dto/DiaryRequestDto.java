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

    @Schema(description = "오버레이 요청 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OverlayRequest {

        @Schema(example = "오버레이 이미지 URL")
        @NotEmpty
        private String imageUrl;

        @Schema(example = "이미지 위에 표시할 문구")
        @NotEmpty
        @Size(max = 100)
        private String phrase;

        @Schema(example = "문구 출처")
        private String source;
    }
} 