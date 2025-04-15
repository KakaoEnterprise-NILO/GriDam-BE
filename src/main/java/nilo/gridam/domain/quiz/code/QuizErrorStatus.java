package nilo.gridam.domain.quiz.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum QuizErrorStatus implements ApiErrorCodeInterface {

    // Game Error Status
    MISSING_DRAWING_DATA(HttpStatus.BAD_REQUEST, "GAME4001", "그림데이터가 누락되었습니다."),
    DRAWING_SAVE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "GAME5001", "그림 저장에 실패했습니다."),
    INVALID_ANSWER_FORMAT(HttpStatus.BAD_REQUEST, "GAME4004", "유효한 정답을 입력해야 합니다."),
    GAME_TERMINATION_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "GAME5002", "네트워크 오류로 인해 게임 종료를 실패했습니다."),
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