package nilo.gridam.domain.image.converter;

import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.enums.ImageSource;
import nilo.gridam.domain.enums.ImageType;
import nilo.gridam.domain.enums.Keyword;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.ImageFile;

public class ImageConverter {

    public static ImageFile toImage(String imageUrl) {
        return ImageFile.builder()
                .url(imageUrl)
                .build();
    }

    public static ImageResponseDto.ImageUpload toUploadDto(ImageFile imageFile) {
        return ImageResponseDto.ImageUpload.builder()
                .id(imageFile.getId())
                .build();
    }

    public static ImageFile toSaveImage(ImageRequestDto.SaveImage request) {
        return ImageFile.builder()
                .url(request.getUrl())
                .imageType(ImageType.of(request.getImageType()))
                .emotionTag(Emotion.of(request.getEmotionTag()))
                .keyword(Keyword.of(request.getKeyword()))
                .apiImageId(request.getApiImageId())
                .imageSource(ImageSource.of(request.getImageSource()))
                .build();
    }

    public static ImageResponseDto.ImageSave toSaveDto(ImageFile imageFile) {
        return ImageResponseDto.ImageSave.builder()
                .id(imageFile.getId())
                .url(imageFile.getUrl())
                .build();
    }
}

