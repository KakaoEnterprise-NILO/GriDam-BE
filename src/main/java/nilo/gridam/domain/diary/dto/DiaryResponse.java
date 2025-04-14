package nilo.gridam.domain.diary.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiaryResponse {
    private UUID id;
    private UUID childId;
    private String childName;
    private Long imageId;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ListResponse {
        private List<DiaryResponse> diaries;
        private int totalPages;
        private long totalElements;
        private int currentPage;
        private int size;
    }
}
