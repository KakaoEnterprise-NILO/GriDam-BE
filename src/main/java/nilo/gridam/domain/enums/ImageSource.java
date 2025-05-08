package nilo.gridam.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.domain.image.code.ImageErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@AllArgsConstructor
public enum ImageSource {
    PEXELS,
    UNSPLASH,
    PIXABAY;

    public static ImageSource of(String value) {
        try {
            return ImageSource.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new RestApiException(ImageErrorStatus.INVALID_IMAGE_SOURCE);
        }
    }
}
