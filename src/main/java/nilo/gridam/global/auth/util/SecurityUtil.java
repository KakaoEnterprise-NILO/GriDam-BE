package nilo.gridam.global.auth.util;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import nilo.gridam.global.exception.code.status.GlobalErrorStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class SecurityUtil {

    private final UserRepository userRepository;

    public UUID getCurrentUserId() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {
            log.error("Security Context에 인증 정보가 없습니다.");
            throw new RestApiException(GlobalErrorStatus.NOT_EXIST_AUTH_INFO);
        }

        String userID = authentication.getName(); // userID 반환
        log.debug("인증된 사용자명: {}", userID);

        try {
            User user = userRepository.findByUserID(userID)
                    .orElseThrow(() -> new RestApiException(GlobalErrorStatus.NOT_EXIST_AUTH_INFO));
            UUID userId = user.getId();
            log.debug("현재 인증된 사용자 ID: {}", userId);
            return userId;
        } catch (Exception e) {
            log.error("사용자 ID 조회 중 오류 발생: {}", e.getMessage());
            throw new RestApiException(GlobalErrorStatus.NOT_EXIST_AUTH_INFO);
        }
    }
}