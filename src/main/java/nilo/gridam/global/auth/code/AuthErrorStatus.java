package nilo.gridam.global.auth.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum AuthErrorStatus implements ApiErrorCodeInterface {

    // Auth Error Status
    INVALID_TOKEN(HttpStatus.BAD_REQUEST, "AUTH4001", "잘못된 토큰입니다."),
    TOKEN_EXPIRE_ERROR(HttpStatus.UNAUTHORIZED, "AUTH4002", "Access Token이 만료되었습니다."),
    TOKEN_DOES_NOT_EXIST(HttpStatus.NOT_FOUND, "AUTH4003", "Refresh Token이 존재하지 않습니다."),
    TOKEN_REISSUE_ERROR(HttpStatus.UNAUTHORIZED, "AUTH4004", "Refresh Token이 만료 되었거나 유효하지 않습니다."),
    INVALID_TOKEN_INFO(HttpStatus.BAD_REQUEST, "AUTH4005", "토큰 정보가 잘못되었습니다."),
    NOT_EXIST_AUTH_INFO(HttpStatus.BAD_REQUEST, "AUTH4006", "인증 정보가 없습니다."),
    INVALID_AUTH_TYPE(HttpStatus.BAD_REQUEST, "AUTH4007", "잘못된 인증 정보 타입입니다."),
    SMS_AUTH_FAIL(HttpStatus.BAD_REQUEST, "AUTH4008", "인증번호가 일치하지 않습니다."),
    SMS_SEND_LIMIT(HttpStatus.BAD_REQUEST, "AUTH4008", "30초내로 재발송이 불가능합니다."),

    // Naver Error Status
    NAVER_TOKEN_REQUEST_FAIL(HttpStatus.BAD_REQUEST, "AUTH5001", "네이버 토큰 요청에 실패했습니다."),
    NAVER_TOKEN_PARSING_FAIL(HttpStatus.BAD_REQUEST, "AUTH5002", "네이버 토큰 파싱에 실패했습니다."),
    NAVER_PROFILE_REQUEST_FAIL(HttpStatus.BAD_REQUEST, "AUTH5003", "네이버 프로필 요청에 실패했습니다."),
    NAVER_PROFILE_PARSING_FAIL(HttpStatus.BAD_REQUEST, "AUTH5004", "네이버 프로필 파싱에 실패했습니다."),
    NAVER_STATE_MISMATCH(HttpStatus.BAD_REQUEST, "AUTH5005", "네이버 인증 상태값이 일치하지 않습니다."),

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
