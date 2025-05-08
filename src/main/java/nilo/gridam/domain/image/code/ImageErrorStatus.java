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
    UNSUPPORTED_FILE_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "IMAGE4001", "지원하지 않는 이미지 파일 형식입니다."),
    MAX_FILE_COUNT_EXCEED(HttpStatus.BAD_REQUEST, "IMAGE4002", "2개 이상의 이미지 파일을 첨부할 수 없습니다."),
    FILE_SIZE_EXCEEDED(HttpStatus.PAYLOAD_TOO_LARGE, "IMAGE4003", "이미지 파일 용량 제한을 초과했습니다."),
    PICTURE_UPLOAD_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "IMAGE5004", "이미지 파일 업로드에 실패했습니다."),
    FILE_NOT_FOUND(HttpStatus.NOT_FOUND, "IMAGE4005", "이미지 파일을 찾을 수 없습니다."),
    INVALID_IMAGE_SOURCE(HttpStatus.BAD_REQUEST, "IMAGE4006", "유효하지 않은 이미지 소스입니다."),
    INVALID_IMAGE_TYPE(HttpStatus.BAD_REQUEST, "IMAGE4007", "유효하지 않은 이미지 타입입니다."),
    INVALID_EMOTION(HttpStatus.BAD_REQUEST, "IMAGE4008", "유효하지 않은 감정입니다."),
    INVALID_KEYWORD(HttpStatus.BAD_REQUEST, "IMAGE4009", "유효하지 않은 키워드입니다.")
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