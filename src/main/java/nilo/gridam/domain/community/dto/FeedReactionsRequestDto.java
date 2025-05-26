package nilo.gridam.domain.community.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import nilo.gridam.domain.enums.ReactionType;

@NoArgsConstructor
@Data
@Builder
public class FeedReactionsRequestDto {
    @Schema(description = "피드 반응 등록 DTO")
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReactToFeed {
        private ReactionType reactionType;
    }
}
