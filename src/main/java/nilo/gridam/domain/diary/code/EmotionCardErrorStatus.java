package nilo.gridam.domain.diary.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum EmotionCardErrorStatus implements ApiErrorCodeInterface {

    EMOTION_CARD_NOT_FOUND(HttpStatus.NOT_FOUND, "EMOTIONCARD4001", "존재하지 않는 감정카드입니다."),
    EMOTION_STAT_NOT_FOUND(HttpStatus.NOT_FOUND, "EMOTIONSTAT4001", "존재하지 않는 감정통계입니다."),
    OVERLAY_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "EMOTIONCARD5001", "오버레이 이미지 생성에 실패했습니다.");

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
