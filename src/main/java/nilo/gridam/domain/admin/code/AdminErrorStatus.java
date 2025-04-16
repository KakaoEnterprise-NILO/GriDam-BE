package nilo.gridam.domain.admin.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum AdminErrorStatus implements ApiErrorCodeInterface {

    // Admin Error Status
    UNAUTHORIZED_ADMIN_ASSIGN(HttpStatus.UNAUTHORIZED, "ADMIN5001", "일반 관리자가 일반 관리자를 최고 관리자로 변경할 수 없습니다."),
    DELETE_COMMON_POST(HttpStatus.UNAUTHORIZED, "ADMIN5002", "관리자가 신고 당한 게시물 이외의 게시글을 삭제할 수 없습니다."),
    FORBIDDEN_COMMON_USER(HttpStatus.UNAUTHORIZED, "ADMIN5003", "관리자가 신고 당한 사용자 이외의 사용자를 정지할 수 없습니다."),
    MISSING_INPUT_VALUE(HttpStatus.BAD_REQUEST, "ADMIN5004", "필수 입력 항목이 누락되었습니다."),
    MAX_FILE_COUNT_EXCEEDED(HttpStatus.BAD_REQUEST, "ADMIN5005", "2개 이상의 파일을 첨부할 수 없습니다."),
    NOTIFICATION_NOT_FOUND(HttpStatus.NOT_FOUND, "ADMIN5006", "삭제된 공지글을 조회할 수 없습니다."),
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