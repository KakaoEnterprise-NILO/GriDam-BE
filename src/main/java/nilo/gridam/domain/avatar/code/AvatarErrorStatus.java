package nilo.gridam.domain.avatar.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum AvatarErrorStatus implements ApiErrorCodeInterface {

    // ChatBot Error Status
    INVALID_USER_INPUT(HttpStatus.BAD_REQUEST, "BOT4001", "사용자가 잘못된 형식 또는 내용을 입력했습니다."),
    UNRECOGNIZED_REQUEST(HttpStatus.BAD_REQUEST, "BOT4002", "챗봇이 이해할 수 없는 요청입니다."),
    NLP_ERROR_HANDLING(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5003", "NLP 기능이 제대로 작동하지 않았습니다."),
    SYSTEM_INTEGRATION_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5004", "외부 시스템과 통합하는 과정에서 오류가 발생했습니다."),
    NETWORK_CONNECT(HttpStatus.SERVICE_UNAVAILABLE, "BOT5005", "서버와의 연결에 실패했습니다."),
    DATABASE_QUERY(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5006", "데이터베이스에 쿼리를 실행하는 과정에서 오류가 발생했습니다."),
    USER_SESSION_MANAGEMENT(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5007", "사용자의 세션을 관리하는 과정에서 오류가 발생했습니다."),
    FUNCTION_LIMIT_EXCEEDED(HttpStatus.TOO_MANY_REQUESTS, "BOT4008", "사용 제한을 초과했습니다."),
    SERVER_OVERLOAD(HttpStatus.SERVICE_UNAVAILABLE, "BOT5009", "서버가 과부하 상태입니다."),
    AVATAR_GENERATE_FAIL(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5010", "아바타 생성에 실패해습니다."),
    AVATAR_NOT_FOUND(HttpStatus.NOT_FOUND, "BOT5011", "아바타가 존재하지 않습니다.."),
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