package nilo.gridam.domain.image.converter;

import nilo.gridam.domain.image.entity.Image;
import org.springframework.web.multipart.MultipartFile;

public class ImageConverter {
    public static Image toEntity(MultipartFile file, String explanation) {
        return Image.builder()
                .explanation(explanation)
                .url(file.getOriginalFilename())
                .build();
    }
}
