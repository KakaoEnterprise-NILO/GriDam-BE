package nilo.gridam.domain.diary.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum DiaryErrorStatus implements ApiErrorCodeInterface {

    // Diary Error Status
    TEXT_NO_ATTACHED(HttpStatus.BAD_REQUEST, "DIARY4001", "일기(텍스트)를 작성하지 않았습니다."),
    DIARY_NOT_FOUND(HttpStatus.NOT_FOUND, "DIARY4002", "존재하지 않는 일기입니다."),
    INVALID_EMOTION(HttpStatus.BAD_REQUEST, "DIARY4003", "잘못된 감정입니다."),
    HASHTAG_NOT_FOUNT(HttpStatus.NOT_FOUND, "DIARY4004", "존재하지 않는 해시태그입니다."),
    UNAUTHORIZED_DIARY(HttpStatus.UNAUTHORIZED, "DIARY4005", "해당 일기에 대한 권한이 없습니다."),

    // Analysis Error Status
    NO_REPORT_PICTURE(HttpStatus.NOT_FOUND, "ANALYSIS4001", "요청한 사진을 찾지 못했습니다."),
    AI_ANALYSIS_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "ANALYSIS5002", "AI API 측의 오류로 분석을 실패했습니다."),
    ANALYSIS_NOT_FOUND(HttpStatus.NOT_FOUND, "ANALYSIS5002", "분석 결과를 찾을 수 없습니다."),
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