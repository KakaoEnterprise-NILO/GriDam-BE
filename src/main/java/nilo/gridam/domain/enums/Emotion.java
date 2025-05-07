package nilo.gridam.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.community.code.CommunityErrorStatus;
import nilo.gridam.domain.diary.code.DiaryErrorStatus;
import nilo.gridam.domain.image.code.ImageErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@Slf4j
@RequiredArgsConstructor
public enum Emotion {
    HAPPY("행복"),
    SAD("슬픔"),
    JOY("기쁨"),
    ANXIOUS("불안"),
    ANGRY("화남"),
    SURPRISE("놀람"),
    DISGUST("역겨움"),
    FEAR("두려움"),
    NONE("없음");

    @JsonValue
    private final String value;

    @JsonCreator // JSON -> Enum 변환 (역직렬화)
    public static Emotion from(String param) {
        for (Emotion emotion : Emotion.values()) {
            if (emotion.getValue().equals(param) || emotion.name().equals(param)) { // ✅ 한글 값과 Enum name 둘 다 허용
                return emotion;
            }
        }
        log.error("Emotion.from() exception occur param: {}", param);
        throw new RestApiException(DiaryErrorStatus.INVALID_EMOTION);
    }

    public static Emotion of(String value) {
        try {
            return Emotion.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new RestApiException(ImageErrorStatus.INVALID_EMOTION);
        }
    }
}
