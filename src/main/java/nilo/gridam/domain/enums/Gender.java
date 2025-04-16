package nilo.gridam.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@Slf4j
@RequiredArgsConstructor
public enum Gender {
    MALE("남자"),
    FEMALE("여자");

    @JsonValue
    private final String value;

    @JsonCreator // JSON -> Enum 변환 (역직렬화)
    public static Gender from(String param) {
        for (Gender gender : Gender.values()) {
            if (gender.getValue().equals(param) || gender.name().equals(param)) { // ✅ 한글 값과 Enum name 둘 다 허용
                return gender;
            }
        }
        log.error("Gender.from() exception occur param: {}", param);
        throw new RestApiException(UserErrorStatus.INVALID_GENDER);
    }
}
