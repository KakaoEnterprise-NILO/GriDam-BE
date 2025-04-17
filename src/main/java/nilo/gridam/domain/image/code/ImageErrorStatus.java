package nilo.gridam.domain.image.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ImageErrorStatus implements ApiErrorCodeInterface {

    // Image Error Status
    UNSUPPORTED_FILE_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "FILE4001", "지원하지 않는 파일 형식입니다."),
    MAX_FILE_COUNT_EXCEED(HttpStatus.BAD_REQUEST, "FILE4002", "2개 이상의 파일을 첨부할 수 없습니다."),
    FILE_SIZE_EXCEEDED(HttpStatus.PAYLOAD_TOO_LARGE, "FILE4003", "파일 용량 제한을 초과했습니다."),
    PICTURE_UPLOAD_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "FILE5004", "파일 업로드에 실패했습니다."),
    FILE_NOT_FOUND(HttpStatus.NOT_FOUND, "FILE4005", "파일을 찾을 수 없습니다."),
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