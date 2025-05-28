package nilo.gridam.domain.user.code;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum UserErrorStatus implements ApiErrorCodeInterface {
    // User Error Status
    REQUIRED_AGREEMENT_NOT_CHECKED(HttpStatus.BAD_REQUEST, "USER4001", "이용약관 및 개인정보 처리방침에 동의하지 않았습니다."),
    INVALID_EMAIL_FORMAT(HttpStatus.BAD_REQUEST, "USER4002", "잘못된 이메일 형식입니다."),
    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "USER4003", "이미 등록된 이메일입니다."),
    INVALID_VERIFICATION_CODE(HttpStatus.BAD_REQUEST, "USER4004", "인증 코드가 불일치하거나 만료되었습니다."),
    INVALID_PASSWORD(HttpStatus.BAD_REQUEST, "USER4005", "비밀번호 규칙을 지켜야합니다"),
    PASSWORD_MISMATCH(HttpStatus.BAD_REQUEST, "USER4006", "비밀번호와 확인용 비밀번호가 불일치합니다."),
    DUPLICATE_NICKNAME(HttpStatus.CONFLICT, "USER4007", "이미 사용 중인 닉네임입니다."),
    AGE_RESTRICTION(HttpStatus.FORBIDDEN, "USER4008", "만 14세 미만 사용자는 접근이 불가능합니다."),
    MISSING_USER_INPUT(HttpStatus.BAD_REQUEST, "USER4009", "필수 입력 값 미입력되었습니다."),
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "USER4010", "입력값 형식 또는 범위가 일치하지 않습니다."),
    SOCIAL_AUTH_ERROR(HttpStatus.BAD_REQUEST, "USER4011", "소셜 플랫폼 인증 과정 중 오류가 발생했습니다."),
    MISSING_ADDITIONAL_INFO(HttpStatus.BAD_REQUEST, "USER4012", "추가 정보 입력하지 않았습니다"),
    AUTH_FAILED(HttpStatus.UNAUTHORIZED, "USER4013", "아이디 및 비밀번호가 일치하지 않습니다."),
    FORBIDDEN_USER_ACCESS(HttpStatus.FORBIDDEN, "USER4014", "이용이 정지된 사용자입니다."),
    USER_NOT_LOGIN(HttpStatus.UNAUTHORIZED, "USER4015", "비로그인 상태에서 접근할 수 없습니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER4016", "존재하지 않는 사용자입니다."),
    TOKE_DELETE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "USER5017", "토큰 삭제 오류입니다."),
    ALREADY_EXIST_USER(HttpStatus.BAD_REQUEST, "USER4018", "이미 존재하는 사용자입니다."),
    ALREADY_LOGOUT(HttpStatus.BAD_REQUEST, "USER4019", "이미 로그아웃 된 사용자입니다."),
    INVALID_SOCIAL_TYPE(HttpStatus.BAD_REQUEST, "USER4020", "잘못된 소셜 타입입니다."),
    PASSWORD_WRONG(HttpStatus.BAD_REQUEST, "USER4021", "비밀번호가 틀렸습니다."),
    PASSWORD_SAME_AS_BEFORE(HttpStatus.BAD_REQUEST, "USER4022", "이전 비밀번호와 동일합니다."),
    USER_FORBIDDEN(HttpStatus.FORBIDDEN, "USER4023", "접근 권한이 없는 사용자입니다."),

    // Resign Error Status
    UNAUTHORIZED_ACCESS(HttpStatus.UNAUTHORIZED, "RESIGN4001", "비로그인 상태에서 탈퇴할 수 없습니다."),
    MISSING_RESIGN_REASON(HttpStatus.BAD_REQUEST, "RESIGN4002", "탈퇴 사유를 입력해야합니다."),
    RESIGN_PROCESS_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "RESIGN4003", "회원 탈퇴 처리 중 서버 오류가 발생했습니다."),
    DELETE_USER_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "RESIGN4004", "회원 정보 삭제 중 오류가 발생했습니다."),

    // Follow Error Status
    SELF_FOLLOW(HttpStatus.BAD_REQUEST, "FOLLOW4001", "자기 자신을 팔로우할 수 없습니다."),
    ALREADY_FOLLOW(HttpStatus.BAD_REQUEST, "FOLLOW4002", "이미 팔로우한 유저입니다."),
    FOLLOW_NOT_FOUND(HttpStatus.NOT_FOUND, "FOLLOW4003", "팔로우 관계가 존재하지 않습니다."),
    INVALID_FOLLOW_TYPE(HttpStatus.BAD_REQUEST, "FOLLOW4004", "잘못된 팔로우 타입입니다."),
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