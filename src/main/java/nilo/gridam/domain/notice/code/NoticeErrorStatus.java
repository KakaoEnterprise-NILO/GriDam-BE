package nilo.gridam.domain.notice.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum NoticeErrorStatus implements ApiErrorCodeInterface {

    // Notice Error Status
    NETWORK_ERROR(HttpStatus.SERVICE_UNAVAILABLE, "NOTICE4001", "인터넷 연결 불안정합니다."),
    NOTIFICATION_DELAYED(HttpStatus.SERVICE_UNAVAILABLE, "NOTICE4002", "서버와의 연결이 끊겼습니다."),
    NO_NOTIFICATION_HISTORY(HttpStatus.NO_CONTENT, "NOTICE4003", "보관 기간이 지난 알림입니다."),
    EMPTY_NOTIFICATION_LIST(HttpStatus.NO_CONTENT, "NOTICE4004", "알림 내역이 없습니다"),
    UNSAVED_SETTINGS(HttpStatus.BAD_REQUEST, "NOTICE4005", "저장되지 않은 설정입니다."),
    INVALID_NOTICE_TYPE(HttpStatus.BAD_REQUEST, "NOTICE4006", "잘못된 알림 타입입니다."),
    ;

    private final HttpStatus httpStatus;
    private final boolean isSuccess = false;
    private final String code;
    private final String message;

    @Override
    public ApiCodeDto getErrorCode() {
        return ApiCodeDto.builder()
                .httpStatus(httpStatus)
                .isSuccess(isSuccess)
                .code(code)
                .message(message)
                .build();
    }
}