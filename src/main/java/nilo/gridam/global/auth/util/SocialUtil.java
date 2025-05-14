package nilo.gridam.global.auth.util;

import lombok.Builder;
import lombok.Getter;
import nilo.gridam.domain.enums.SocialType;

public interface SocialUtil {

    SocialType getSocialType();

    String getLoginUri();

    void validateAndDeleteState(String state);

    String getAccessToken(String code, String state);

    SocialProfile getProfile(String accessToken);

    @Getter
    @Builder
    class SocialProfile {
        private final String id;
        private final String nickname;
        private final String phoneNum;
    }
}
