package nilo.gridam.domain.community.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import nilo.gridam.domain.enums.ReactionType;

import java.util.UUID;

@NoArgsConstructor
@Data
@Builder
public class FeedReactionsResponseDto {
    @Schema(description = "피드 반응 등록 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReactToFeed {
        private Long id;
        private Long feedId;
        private UUID userId;
        private ReactionType reactionType;
    }
}
