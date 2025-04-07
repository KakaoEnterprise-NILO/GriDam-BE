package nilo.gridam.global.exception;

import lombok.AllArgsConstructor;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;

@AllArgsConstructor
public class RestApiException extends RuntimeException {

    private final ApiErrorCodeInterface errorCode; //추상화 시킨 인터페이스를 받아서 사용

    // 추상화 시킨 ErrorCode의 getErrorCode()를 사용하여 ErrorCode를 반환
    public ApiCodeDto getErrorCode() {
        return this.errorCode.getErrorCode();
    }
}
