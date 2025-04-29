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
public enum ReportTargetType {
    FEED("피드"),
    COMMENT("댓글");

    @JsonValue
    private final String value;

    @JsonCreator // JSON -> Enum 변환 (역직렬화)
    public static ReportTargetType from(String param) {
        for (ReportTargetType targetType : ReportTargetType.values()) {
            if (targetType.getValue().equals(param) || targetType.name().equals(param)) { // ✅ 한글 값과 Enum name 둘 다 허용
                return targetType;
            }
        }
        log.error("ReportTargetType.from() exception occur param: {}", param);
        throw new RestApiException(CommunityErrorStatus.INVALID_TARGET_TYPE);
    }
}
