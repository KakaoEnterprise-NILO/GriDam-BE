package nilo.gridam.domain.community.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import nilo.gridam.domain.enums.Emotion;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@Data
@Builder
public class FeedResponseDto {
    @Schema(description = "일기 작성 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UploadFeed {
        private Long id;
        private UUID userId;
        private Long emotionCardId;
        private String content;
        private boolean isPublic;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Schema(description = "피드 리스트 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetFeedList {
        List<GetFeed> feedList;
        private UUID userId;
    }

    @Schema(description = "피드 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetFeed {
        private Long id;
        private Long emotionCardId;
        private String content;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Schema(description = "피드 공개여부 수정 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateFeedPublicStatus {
        private Long id;
        private boolean isPublic;
        private LocalDateTime updatedAt;
    }
}
