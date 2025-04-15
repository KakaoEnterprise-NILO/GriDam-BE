package nilo.gridam.domain.mission.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum MissionErrorStatus implements ApiErrorCodeInterface {

    // Mission Error Status
    INVALID_MISSION_INFO(HttpStatus.BAD_REQUEST, "MISSION4001", "미션 정보가 유효하지 않거나 누락되었습니다."),
    MISSION_NOT_FOUND(HttpStatus.NOT_FOUND, "MISSION4002", "존재하지 않는 미션입니다."),
    INVALID_MISSION_REQUIREMENT(HttpStatus.BAD_REQUEST, "MISSION4003", "잘못된 달성 조건 유형입니다."),
    INVALID_REPEAT_ABLE_MISSION(HttpStatus.BAD_REQUEST, "MISSION4004", "잘못된 반복 여부입니다."),
    INVALID_MISSION_INTERVAL(HttpStatus.BAD_REQUEST, "MISSION4005", "잘못된 기간 설정입니다."),
    INVALID_TARGET_COUNT(HttpStatus.BAD_REQUEST, "MISSION4006", "잘못된 타겟 카운트입니다."),
    INVALID_EVENT_TYPE(HttpStatus.BAD_REQUEST, "MISSION4007", "잘못된 미션 이벤트 유형입니다."),
    INVALID_ACHIEVE_DATE(HttpStatus.BAD_REQUEST, "MISSION4008", "잘못된 미션 달성 시간 유형입니다."),
    INVALID_RESET_AT(HttpStatus.BAD_REQUEST, "MISSION4009", "잘못된 미션 리셋 시간 유형입니다."),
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