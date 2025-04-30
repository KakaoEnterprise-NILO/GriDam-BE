package nilo.gridam.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.community.code.CommunityErrorStatus;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@Slf4j
@RequiredArgsConstructor
public enum SocialType {
    KAKAO("카카오"),
    NAVER("네이버");

    @JsonValue
    private final String value;

    @JsonCreator // JSON -> Enum 변환 (역직렬화)
    public static SocialType from(String param) {
        for (SocialType socialType : SocialType.values()) {
            if (socialType.getValue().equals(param) || socialType.name().equals(param)) { // ✅ 한글 값과 Enum name 둘 다 허용
                return socialType;
            }
        }
        log.error("SocialType.from() exception occur param: {}", param);
        throw new RestApiException(UserErrorStatus.INVALID_SOCIAL_TYPE);
    }
}
