package nilo.gridam.global.auth.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.global.auth.code.AuthErrorStatus;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class KakaoUtil implements SocialUtil {

    private final RedisUtil redisUtil;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${spring.security.oauth2.client.registration.kakao.client-id}")
    private String clientId;
    @Value("${spring.security.oauth2.client.registration.kakao.redirect-uri}")
    private String redirectUri;
    @Value("${spring.security.oauth2.client.registration.kakao.authorization-grant-type}")
    private String grantType;
    @Value("${spring.security.oauth2.client.provider.kakao.authorization-uri}")
    private String authorizationUri;
    @Value("${spring.security.oauth2.client.provider.kakao.token-uri}")
    private String tokenUri;
    @Value("${spring.security.oauth2.client.provider.kakao.user-info-uri}")
    private String userInfoUri;

    @Override
    public SocialType getSocialType() {
        return SocialType.KAKAO;
    }

    // 1. 카카오 로그인 URL 생성
    @Override
    public String getLoginUri() {
        String state = UUID.randomUUID().toString();
        redisUtil.saveState(state); // TTL 5분 등 내부에서 설정

        return authorizationUri
                + "?client_id=" + clientId
                + "&redirect_uri=" + redirectUri
                + "&response_type=code"
                + "&state=" + state;
    }

    // 2. state 검증 및 삭제
    @Override
    public void validateAndDeleteState(String state) {
        if (!redisUtil.existsState(state)) {
            throw new RestApiException(AuthErrorStatus.STATE_MISMATCH);
        }
        redisUtil.deleteState(state);
    }

    // 3. 인가코드로 access_token 발급
    @Override
    public String getAccessToken(String code, String state) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", grantType);
        params.add("client_id", clientId);
        params.add("redirect_uri", redirectUri);
        params.add("code", code);
        params.add("state", state);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                tokenUri,
                HttpMethod.POST,
                request,
                String.class
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RestApiException(AuthErrorStatus.TOKEN_REQUEST_FAIL);
        }

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(response.getBody());
            return jsonNode.get("access_token").asText();
        } catch (Exception e) {
            throw new RestApiException(AuthErrorStatus.TOKEN_PARSING_FAIL);
        }
    }

    // 4. access_token으로 카카오 사용자 정보 조회
    @Override
    public SocialProfile getProfile(String accessToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", "Bearer " + accessToken);
        headers.add("Content-type", "application/x-www-form-urlencoded;charset=utf-8");
        HttpEntity<Void> request = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                userInfoUri,
                HttpMethod.GET,
                request,
                String.class
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RestApiException(AuthErrorStatus.PROFILE_REQUEST_FAIL);
        }

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode root = objectMapper.readTree(response.getBody());
            long id = root.get("id").asLong();
            String nickname = root.path("properties").path("nickname").asText("닉네임 미등록");
            return SocialProfile.builder()
                    .id(String.valueOf(id))
                    .nickname(nickname)
                    .phoneNum("전화번호 미등록")
                    .build();
        } catch (Exception e) {
            throw new RestApiException(AuthErrorStatus.PROFILE_PARSING_FAIL);
        }
    }
}
