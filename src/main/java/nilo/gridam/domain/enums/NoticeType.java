package nilo.gridam.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.notice.code.NoticeErrorStatus;
import nilo.gridam.global.exception.RestApiException;

@Getter
@Slf4j
@RequiredArgsConstructor
public enum NoticeType {
    FEED("피드 생성"),
    REACTION("피드 반응"),
    COMMENT("댓글 작성"),
    COMMENT_LIKE("댓글 좋아요"),
    FOLLOW("팔로우");


    @JsonValue
    private final String value;

    @JsonCreator // JSON -> Enum 변환 (역직렬화)
    public static NoticeType from(String param) {
        for (NoticeType noticeType : NoticeType.values()) {
            if (noticeType.getValue().equals(param) || noticeType.name().equals(param)) { // ✅ 한글 값과 Enum name 둘 다 허용
                return noticeType;
            }
        }
        log.error("NoticeType.from() exception occur param: {}", param);
        throw new RestApiException(NoticeErrorStatus.INVALID_NOTICE_TYPE);
    }
}
