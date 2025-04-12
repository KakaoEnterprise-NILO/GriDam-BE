package nilo.gridam.domain.Image.converter;

import nilo.gridam.domain.Image.entity.Image;
import org.springframework.web.multipart.MultipartFile;

public class ImageConverter {
    public static Image toEntity(MultipartFile file, String explanation) {
        return Image.builder()
                .explanation(explanation)
                .url(file.getOriginalFilename())
                .build();
    }
}
