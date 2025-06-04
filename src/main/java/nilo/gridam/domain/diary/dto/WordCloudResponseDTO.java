package nilo.gridam.domain.diary.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class WordCloudResponseDTO {
    private List<ImageUrl> imageUrls;
    private String generatedAt;
    private String nextGeneration;

    @Getter
    @Builder
    public static class ImageUrl {
        private String emotion;
        private String url;
    }
} 