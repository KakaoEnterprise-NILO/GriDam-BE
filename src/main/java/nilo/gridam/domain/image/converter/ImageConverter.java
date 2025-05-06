package nilo.gridam.domain.image.converter;

import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.Image;

public class ImageConverter {

    public static Image toImage(String imageUrl) {
        return Image.builder()
                .url(imageUrl)
                .build();
    }

    public static ImageResponseDto.ImageUpload toUploadDto(Image image) {
        return ImageResponseDto.ImageUpload.builder()
                .id(image.getId())
                .build();
    }
}

