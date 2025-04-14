package nilo.gridam.domain.diary.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@Data
@Builder
public class DiaryResponseDto {
    @Schema(description = "일기 상세 조회 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class detailResponse {
        private UUID id;
        private UUID childId;
        private String childName;
        private Long imageId;
        private String content;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Schema(description = "일기 리스트 반환 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ListResponse {
        private List<DiaryResponseDto.detailResponse> diaries;
        private int totalPages;
        private long totalElements;
        private int currentPage;
        private int size;
    }
}
