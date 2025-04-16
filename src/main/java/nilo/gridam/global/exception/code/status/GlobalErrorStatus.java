package nilo.gridam.global.exception.code.status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import nilo.gridam.global.exception.code.ApiCodeDto;
import nilo.gridam.global.exception.code.ApiErrorCodeInterface;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum GlobalErrorStatus implements ApiErrorCodeInterface {

    // 가장 일반적인 응답
    _INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "COMMON500", "서버 에러, 관리자에게 문의 바랍니다."),
    _BAD_REQUEST(HttpStatus.BAD_REQUEST, "COMMON400", "잘못된 요청입니다."),
    _UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "COMMON401", "인증이 필요합니다."),
    _VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "COMMON402", "Validation Error입니다."),
    _FORBIDDEN(HttpStatus.FORBIDDEN, "COMMON403", "금지된 요청입니다."),
    _NOT_FOUND(HttpStatus.NOT_FOUND, "COMMON404", "요청한 정보를 찾을 수 없습니다."),
    _METHOD_ARGUMENT_ERROR(HttpStatus.BAD_REQUEST, "COMMON405", "Argument Type이 올바르지 않습니다."),
    _INTERNAL_PAGE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "COMMON500", "페이지 에러, 0 이상의 페이지를 입력해주세요"),
    DATABASE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "SYS5001", "데이터베이스 오류 발생"),

    // For test
    TEMP_EXCEPTION(HttpStatus.BAD_REQUEST, "TEMP4001", "예외처리 테스트입니다."),

    // User Error Status
    REQUIRED_AGREEMENT_NOT_CHECKED(HttpStatus.BAD_REQUEST, "USER4001", "이용약관 및 개인정보 처리방침에 동의하지 않음"),
    INVALID_EMAIL_FORMAT(HttpStatus.BAD_REQUEST, "USER4002", "잘못된 이메일 형식 입력"),
    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "USER4003", "이미 등록된 이메일 입력"),
    INVALID_VERIFICATION_CODE(HttpStatus.BAD_REQUEST, "USER4004", "인증 코드 불일치 또는 만료"),
    INVALID_PASSWORD(HttpStatus.BAD_REQUEST, "USER4005", "비밀번호 규칙 미준수"),
    PASSWORD_MISMATCH(HttpStatus.BAD_REQUEST, "USER4006", "비밀번호와 확인용 비밀번호 불일치"),
    DUPLICATE_NICKNAME(HttpStatus.CONFLICT, "USER4007", "이미 사용 중인 닉네임 입력"),
    AGE_RESTRICTION(HttpStatus.FORBIDDEN, "USER4008", "만 14세 미만 사용자"),
    MISSING_USER_INPUT(HttpStatus.BAD_REQUEST, "USER4009", "필수 입력 값 미입력"),
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "USER4010", "입력값 형식 또는 범위 불일치"),
    SOCIAL_AUTH_ERROR(HttpStatus.BAD_REQUEST, "USER4011", "소셜 플랫폼 인증 과정 중 오류"),
    MISSING_ADDITIONAL_INFO(HttpStatus.BAD_REQUEST, "USER4012", "추가 정보 입력하지 않음"),
    AUTH_FAILED(HttpStatus.UNAUTHORIZED, "USER4013", "아이디 및 비밀번호가 일치하지 않음"),
    FORBIDDEN_USER_ACCESS(HttpStatus.FORBIDDEN, "USER4014", "이용이 정지된 사용자가 로그인"),
    USER_NOT_LOGIN(HttpStatus.UNAUTHORIZED, "USER4015", "비로그인 상태에서 접근 시도"),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER4016", "존재하지 않는 사용자입니다."),
    TOKE_DELETE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "USER5017", "토큰 삭제 오류"),
    ALREADY_EXIST_USER(HttpStatus.BAD_REQUEST, "USER4018", "사용자가 이미 존재하는 경우"),
    _ALREADY_LOGOUT(HttpStatus.BAD_REQUEST, "USER4019", "사용자가 이미 로그아웃 된 경우"),

    // JWT Error Status
    INVALID_TOKEN(HttpStatus.BAD_REQUEST, "AUTH4001", "토큰이 잘못된 경우 예외 처리"),
    TOKEN_EXPIRE_ERROR(HttpStatus.UNAUTHORIZED, "AUTH4002", "액세스 토큰 만료시 발생"),
    TOKEN_DOES_NOT_EXIST(HttpStatus.NOT_FOUND, "AUTH4003", "Refresh Token이 존재하지 않을 경우"),
    TOKEN_REISSUE_ERROR(HttpStatus.UNAUTHORIZED, "AUTH4004", "리프레시 토큰 만료 또는 유효하지 않음"),
    INVALID_TOKEN_INFO(HttpStatus.BAD_REQUEST, "AUTH4005", "토큰 정보가 잘못된 경우"),
    NOT_EXIST_AUTH_INFO(HttpStatus.BAD_REQUEST, "AUTH4006", "인증 정보가 없습니다."),
    INVALID_AUTH_TYPE(HttpStatus.BAD_REQUEST, "AUTH4007", "잘못된 인증 정보 타입입니다."),

    // Family Error Status
    INVALID_FAMILY_CODE(HttpStatus.NOT_FOUND, "FAMILY4001", "존재하지 않는 가족 식별 코드 입력 시 발생"),
    DUPLICATE_FAMILY_REGISTRATION(HttpStatus.BAD_REQUEST, "FAMILY4002", "이미 가족이 등록된 상태에서 다른 가족 입력 코드를 또 입력"),
    ALREADY_FAMILY_REGISTRATION(HttpStatus.CONFLICT, "FAMILY4003", "이미 가족이 등록된 상태에서 해당 가족 입력 코드를 또 입력"),

    // Resign Error Status
    UNAUTHORIZED_ACCESS(HttpStatus.UNAUTHORIZED, "RESIGN4001", "비로그인 상태에서 회원 탈퇴 시도"),
    MISSING_RESIGN_REASON(HttpStatus.BAD_REQUEST, "RESIGN4002", "탈퇴 사유 입력 없이 탈퇴 시도"),
    RESIGN_PROCESS_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "RESIGN4003", "회원 탈퇴 처리 중 서버 오류 발생"),
    DELETE_USER_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "RESIGN4004", "회원 정보 삭제 중 오류 발생"),

    // Diary Error Status
    PICTURE_NO_ATTACHED(HttpStatus.BAD_REQUEST, "DIARY4001", "그림을 첨부하지 않음"),
    TEXT_NO_ATTACHED(HttpStatus.BAD_REQUEST, "DIARY4002", "일기(텍스트)를 작성하지 않음"),
    DIR_NOT_FOUND(HttpStatus.NOT_FOUND, "DIARY4003", "존재하지 않는 다이어리입니다."),

    // Post Error Status
    MISSING_POST_INPUT(HttpStatus.BAD_REQUEST, "POST4001", "필수 입력 항목 누락"),
    FORBIDDEN_ACCESS(HttpStatus.FORBIDDEN, "POST4006", "작성자가 아닌 사용자가 수정 시도"),
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "POST4007", "입력값 유효성 검사 실패"),
    NOT_POST_OWNER(HttpStatus.FORBIDDEN, "POST4008", "작성자가 아닌 사용자가 삭제 시도"),
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "POST4008", "삭제된 게시글을 조회"),

    // Comment Error Status
    MISSING_COMMENT_CONTENT(HttpStatus.BAD_REQUEST, "COMMENT4001", "댓글 내용을 입력하지 않은 채 댓글 입력 시"),
    COMMENT_TOO_LONG(HttpStatus.BAD_REQUEST, "COMMENT4002", "최대 댓글 입력 수를 초과 시"),
    UNAUTHORIZED_COMMENT_EDIT(HttpStatus.UNAUTHORIZED, "COMMENT4003", "댓글 수정 권한이 없는 자가 댓글 수정을 요청"),
    INVALID_COMMENT_CONTENT(HttpStatus.BAD_REQUEST, "COMMENT4004", "댓글 내용 유효성 검사 실패"),
    UNAUTHORIZED_COMMENT_DELETE(HttpStatus.UNAUTHORIZED, "COMMENT4005", "댓글 삭제 권한이 없는 자가 삭제를 요청"),
    COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "COMMENT4006", "삭제된 댓글을 조회"),
    COMMENT_DELETE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "COMMENT5007", "댓글 삭제 중 데이터베이스 오류 발생"),

    // Badge Error Status
    BADGE_NOT_EXIST(HttpStatus.NOT_FOUND, "BADGE4001", "존재하지 않는 뱃지를 조회"),
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "BADGE4002", "요청 형식이 잘못되었을 경우 발생"),
    BADGE_CONDITION_NOT_MET(HttpStatus.FORBIDDEN, "BADGE4003", "뱃지 획득 조건이 충족되지 않았을 경우 발생"),
    BADGE_ALREADY_ACQUIRED(HttpStatus.CONFLICT, "BADGE4004", "이미 획득한 뱃지를 획득"),

    // Report Error Status
    ALREADY_REPORTED_USER(HttpStatus.CONFLICT, "REPORT4001", "동일한 사용자를 이미 신고"),
    INVALID_REASON_CODE(HttpStatus.BAD_REQUEST, "REPORT4002", "잘못된 신고 사유 코드를 입력 시"),
    TOO_MANY_REPORT(HttpStatus.TOO_MANY_REQUESTS, "REPORT4003", "사용자가 하루/주/월에 허용된 신고 횟수를 초과"),
    INVALID_REPORT(HttpStatus.BAD_REQUEST, "REPORT4004", "신고 요청이 유효성 검사를 통과하지 못했음"),

    // Mission Error Status
    INVALID_MISSION_INFO(HttpStatus.BAD_REQUEST, "MISSION4001", "미션 정보가 유효하지 않거나 누락된 경우"),
    MISSION_NOT_FOUND(HttpStatus.NOT_FOUND, "MISSION4002", "존재하지 않는 미션을 가져오려고 "),
    INVALID_MISSION_REQUIREMENT(HttpStatus.BAD_REQUEST, "MISSION4003", "미션 달성 조건 설정이 잘못된 경우"),
    INVALID_REPEAT_ABLE_MISSION(HttpStatus.BAD_REQUEST, "MISSION4004", "미션 반복 가능 여부 설정이 잘못된 경우"),
    INVALID_MISSION_INTERVAL(HttpStatus.BAD_REQUEST, "MISSION4005", "미션 기간 설정이 잘못된 경우"),
    INVALID_TARGET_COUNT(HttpStatus.BAD_REQUEST, "MISSION4006", "미션 타겟 카운트 설정이 잘못된 경우"),
    INVALID_EVENT_TYPE(HttpStatus.BAD_REQUEST, "MISSION4007", "미션 이벤트 유형 설정이 잘못된 경우"),
    INVALID_ACHIEVE_DATE(HttpStatus.BAD_REQUEST, "MISSION4008", "미션 달성 시간이 설정이 잘못된 경우"),
    INVALID_RESET_AT(HttpStatus.BAD_REQUEST, "MISSION4009", "미션 리셋 시간이 설정이 잘못된 경우"),

    // ChatBot Error Status
    INVALID_USER_INPUT(HttpStatus.BAD_REQUEST, "BOT4001", "사용자가 잘못된 형식 또는 내용으로 입력음도"),
    UNRECOGNIZED_REQUEST(HttpStatus.BAD_REQUEST, "BOT4002", "챗봇이 이해할 수 없는 사용자의 요청을 받았음"),
    NLP_ERROR_HANDLING(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5001", "챗봇의 NLP 기능이 제대로 작동하지 않는 경우"),
    SYSTEM_INTEGRATION_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5002", "챗봇이 외부 시스템과 통합할 때 오류가 발생할시"),
    NETWORK_CONNECT(HttpStatus.SERVICE_UNAVAILABLE, "BOT5003", "챗봇과 서버와의 연결이 실패"),
    DATABASE_QUERY(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5004", "챗봇이 데이터베이스에 쿼리를 실행할 때 오류가 발생"),
    USER_SESSION_MANAGEMENT(HttpStatus.INTERNAL_SERVER_ERROR, "BOT5005", "사용자의 세션을 관리하는 과정에서 오류가 발생"),
    FUNCTION_LIMIT_EXCEEDED(HttpStatus.TOO_MANY_REQUESTS, "BOT4003", "챗봇의 기능 사용 제한을 초과"),
    SERVER_OVERLOAD(HttpStatus.SERVICE_UNAVAILABLE, "BOT5006", "서버가 과부하 상태일 시"),

    // Analysis Error Status
    ANALYSIS_NOT_FOUND(HttpStatus.NOT_FOUND, "ANALYSIS4001", "요청한 분석을 찾지 못한 경우"),
    AI_ANALYSIS_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "ANALYSIS5002", "AI API 측의 오류로 분석을 실패"),
    // Game Error Status
    MISSING_DRAWING_DATA(HttpStatus.BAD_REQUEST, "GAME4001", "그림데이터가 누락됐을 경우"),
    DRAWING_SAVE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "GAME5001", "그림 저장에 실패했을 경우"),
    INVALID_ANSWER_FORMAT(HttpStatus.BAD_REQUEST, "GAME4004", "유효한 정답을 입력하지 않고 접근할 경우"),
    GAME_TERMINATION_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "GAME5002", "게임 진행 중 네트워크 오류로 인해 게임 종료를 실패"),

    // Notice Error Status
    NETWORK_ERROR(HttpStatus.SERVICE_UNAVAILABLE, "NOTICE4001", "인터넷 연결 불안정"),
    NOTIFICATION_DELAYED(HttpStatus.SERVICE_UNAVAILABLE, "NOTICE4002", "서버와의 연결 끊김"),
    NO_NOTIFICATION_HISTORY(HttpStatus.NO_CONTENT, "NOTICE4003", "보관 기간이 지난 알림 자동 삭제"),
    EMPTY_NOTIFICATION_LIST(HttpStatus.NO_CONTENT, "NOTICE4004", "알림 내역 없음"),
    UNSAVED_SETTINGS(HttpStatus.BAD_REQUEST, "NOTICE4005", "'저장' 버튼 미클릭으로 설정 변경 미저장"),

    // Admin Error Status
    UNAUTHORIZED_ADMIN_ASSIGN(HttpStatus.UNAUTHORIZED, "ADMIN5001", "일반 관리자가 일반 관리자를 최고 관리자로 변경"),
    DELETE_COMMON_POST(HttpStatus.UNAUTHORIZED, "ADMIN5002", "관리자가 신고 당한 게시물 이외의 게시글을 삭제하려고 시도"),
    FORBIDDEN_COMMON_USER(HttpStatus.UNAUTHORIZED, "ADMIN5003", "관리자가 신고 당한 사용자 이외의 사용자를 정지하려고 시도"),
    MISSING_INPUT_VALUE(HttpStatus.BAD_REQUEST, "ADMIN5004", "필수 입력 항목 누락"),
    MAX_FILE_COUNT_EXCEEDED(HttpStatus.BAD_REQUEST, "ADMIN5005", "2개 이상의 파일을 첨부하려고 시도"),
    NOTIFICATION_NOT_FOUND(HttpStatus.NOT_FOUND, "ADMIN5006", "삭제된 공지글을 조회"),

    // Image Error Status
    UNSUPPORTED_FILE_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "FILE4001", "지원하지 않는 파일 형식 업로드"),
    MAX_FILE_COUNT_EXCEED(HttpStatus.BAD_REQUEST, "FILE4002", "2개 이상의 파일을 첨부하려고 시도"),
    FILE_SIZE_EXCEEDED(HttpStatus.PAYLOAD_TOO_LARGE, "FILE4003", "파일 용량 제한 초과"),
    FILE_UPLOAD_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "FILE5004", "파일 업로드에 실패"),
    FILE_NOT_FOUND(HttpStatus.NOT_FOUND, "FILE5005", "존재하지 않는 파일입니다.")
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