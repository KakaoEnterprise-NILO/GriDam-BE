package nilo.gridam.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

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
            throw new IllegalArgumentException("유효하지 않은 이미지 소스입니다: " + value);
        }
    }
}
