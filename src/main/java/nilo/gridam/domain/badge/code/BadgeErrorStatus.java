package nilo.gridam.domain.badge.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum BadgeErrorStatus implements ApiErrorCodeInterface {

    // Badge Error Status
    BADGE_NOT_EXIST(HttpStatus.NOT_FOUND, "BADGE4001", "존재하지 않는 뱃지입니다."),
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "BADGE4002", "요청 형식이 잘못되었습니다."),
    BADGE_CONDITION_NOT_MET(HttpStatus.FORBIDDEN, "BADGE4003", "뱃지 획득 조건이 충족되지 않았습니다."),
    BADGE_ALREADY_ACQUIRED(HttpStatus.CONFLICT, "BADGE4004", "이미 획득한 뱃지입니다."),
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