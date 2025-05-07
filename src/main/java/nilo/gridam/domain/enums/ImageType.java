package nilo.gridam.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.domain.image.code.ImageErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@AllArgsConstructor
public enum ImageType {
    ORIGINAL,
    CARD;

    public static ImageType of(String value) {
        try {
            return ImageType.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new RestApiException(ImageErrorStatus.INVALID_IMAGE_TYPE);
        }
    }
}
