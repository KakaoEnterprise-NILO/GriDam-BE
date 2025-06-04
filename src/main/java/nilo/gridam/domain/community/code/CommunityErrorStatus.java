package nilo.gridam.domain.community.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum CommunityErrorStatus implements ApiErrorCodeInterface {

    // Feed Error Status
    FEED_NOT_FOUND(HttpStatus.NOT_FOUND, "FEED4001", "피드를 찾을 수 없습니다."),
    FORBIDDEN_ACCESS(HttpStatus.FORBIDDEN, "FEED4002", "작성자만 수정이 가능합니다."),
    NOT_POST_OWNER(HttpStatus.FORBIDDEN, "FEED4003", "작성자만 삭제가 가능합니다."),
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "FEED4004", "삭제된 게시글을 조회할 수 없습니다."),
    INVALID_REACTION_TYPE(HttpStatus.BAD_REQUEST, "FEED4005", "잘못된 리액션 타입입니다."),
    MISSING_POST_INPUT(HttpStatus.BAD_REQUEST, "FEED4006", "필수 입력 항목이 누락되었습니다."),
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "FEED4007", "유효성 검사에 실패했습니다."),
    UNAUTHORIZED_FEED_CREATION(HttpStatus.FORBIDDEN, "FEED4008", "사용자 본인의 감정 카드만 피드에 업로드할 수 있습니다."),
    // Comment Error Status
    MISSING_COMMENT_CONTENT(HttpStatus.BAD_REQUEST, "COMMENT4001", "댓글 내용을 입력하지 않았습니다"),
    COMMENT_TOO_LONG(HttpStatus.BAD_REQUEST, "COMMENT4002", "최대 댓글 입력 수를 초과했습니다."),
    UNAUTHORIZED_COMMENT_EDIT(HttpStatus.UNAUTHORIZED, "COMMENT4003", "댓글 수정 권한이 없습니다."),
    UNAUTHORIZED_COMMENT_DELETE(HttpStatus.UNAUTHORIZED, "COMMENT4004", "댓글 삭제 권한이 없습니다."),
    INVALID_COMMENT_CONTENT(HttpStatus.BAD_REQUEST, "COMMENT4005", "댓글 내용 유효성 검사 실패했습니다."),
    COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "COMMENT4006", "삭제된 댓글을 조회할 수 없습니다."),
    COMMENT_DELETE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "COMMENT5007", "댓글 삭제 중 데이터베이스 오류가 발생했습니다."),

    // CommentLikes Error Status
    ALREADY_LIKED_COMMENT(HttpStatus.CONFLICT, "COMMENT-LIKES4001", "이미 좋아요를 누른 댓글입니다."),
    COMMENT_LIKE_NOT_FOUND(HttpStatus.NOT_FOUND, "COMMENT-LIKES4002", "좋아요를 찾을 수 없습니다."),

    // Report Error Status
    ALREADY_REPORTED_USER(HttpStatus.CONFLICT, "REPORT4001", "이미 신고한 사용자입니다."),
    INVALID_REASON_CODE(HttpStatus.BAD_REQUEST, "REPORT4002", "잘못된 신고 사유입니다."),
    TOO_MANY_REPORT(HttpStatus.TOO_MANY_REQUESTS, "REPORT4003", "허용된 신고 횟수를 초과했습니다."),
    INVALID_REPORT(HttpStatus.BAD_REQUEST, "REPORT4004", "신고 요청이 유효성 검사를 통과하지 못했습니다"),
    INVALID_TARGET_TYPE(HttpStatus.BAD_REQUEST, "REPORT4005", "잘못된 신고 타겟 타입입니다."),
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