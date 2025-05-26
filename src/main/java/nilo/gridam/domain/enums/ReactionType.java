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
public enum ReactionType {
    LIKE("좋아요"),
    AGREE("공감해요"),
    SAD("슬퍼요"),
    ENCOURAGE("힘내요");

    @JsonValue
    private final String value;

    @JsonCreator // JSON -> Enum 변환 (역직렬화)
    public static ReactionType from(String param) {
        for (ReactionType reactionType : ReactionType.values()) {
            if (reactionType.getValue().equals(param) || reactionType.name().equals(param)) { // ✅ 한글 값과 Enum name 둘 다 허용
                return reactionType;
            }
        }
        log.error("ReactionType.from() exception occur param: {}", param);
        throw new RestApiException(CommunityErrorStatus.INVALID_REACTION_TYPE);
    }
}
