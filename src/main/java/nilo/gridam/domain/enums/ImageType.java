package nilo.gridam.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ImageType {
    ORIGINAL,
    CARD;

    public static ImageType of(String value) {
        try {
            return ImageType.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("유효하지 않은 이미지 타입입니다: " + value);
        }
    }
}
