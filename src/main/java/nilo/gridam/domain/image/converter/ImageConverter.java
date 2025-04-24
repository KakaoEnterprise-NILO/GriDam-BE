package nilo.gridam.domain.image.converter;

import nilo.gridam.domain.enums.EntityType;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.Image;

public class ImageConverter {
    public static Image toEntity(ImageRequestDto.ImageUpload request) {
        String entityId;
        EntityType entityType;

        if(request == null) {
            entityId = null;
            entityType = null;
        } else {
            entityId = request.getEntityId().toString();
            entityType = request.getEntityType();
        }
        return Image.builder()
                .entityId(entityId)
                .entityType(entityType)
                .build();
    }

    public static Image toImage(String imageUrl, EntityType entityType, String entityId) {
        return Image.builder()
                .url(imageUrl)
                .entityType(entityType)
                .entityId(entityId)
                .build();
    }

    public static ImageResponseDto.ImageUpload toUploadDto(Image image) {
        return ImageResponseDto.ImageUpload.builder()
                .id(image.getId())
                .build();
    }
}

