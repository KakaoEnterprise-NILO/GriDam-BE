package nilo.gridam.global.auth.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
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
public class NaverUtil {

    private final RedisUtil redisUtil;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${spring.security.oauth2.client.registration.naver.client-id}")
    private String clientId;
    @Value("${spring.security.oauth2.client.registration.naver.client-secret}")
    private String clientSecret;
    @Value("${spring.security.oauth2.client.registration.naver.redirect-uri}")
    private String redirectUri;
    @Value("${spring.security.oauth2.client.registration.naver.authorization-grant-type}")
    private String authorizationGrantType;
    @Value("${spring.security.oauth2.client.provider.naver.authorization-uri}")
    private String authorizationUri;
    @Value("${spring.security.oauth2.client.provider.naver.token-uri}")
    private String tokenUri;
    @Value("${spring.security.oauth2.client.provider.naver.user-info-uri}")
    private String userInfoUri;

    // 1. state 생성 및 Redis 저장, 네이버 로그인 URL 반환
    public String getNaverLoginUri() {
        String state = UUID.randomUUID().toString();
        redisUtil.saveState(state); // TTL 5분 등 내부에서 설정

        return authorizationUri
                + "?client_id=" + clientId
                + "&redirect_uri=" + redirectUri
                + "&response_type=code"
                + "&state=" + state;
    }

    // 2. state 검증 및 삭제
    public void validateAndDeleteState(String state) {
        if (!redisUtil.existsState(state)) {
            throw new RestApiException(AuthErrorStatus.NAVER_STATE_MISMATCH);
        }
        redisUtil.deleteState(state);
    }

    // 3. 인가코드로 access_token 발급
    public String getAccessToken(String code, String state) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", authorizationGrantType);
        params.add("client_id", clientId);
        params.add("client_secret", clientSecret);
        params.add("code", code);
        params.add("state", state);
        params.add("redirect_uri", redirectUri);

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
            throw new RestApiException(AuthErrorStatus.NAVER_TOKEN_REQUEST_FAIL);
        }

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(response.getBody());
            return jsonNode.get("access_token").asText();
        } catch (Exception e) {
            throw new RestApiException(AuthErrorStatus.NAVER_TOKEN_PARSING_FAIL);
        }
    }

    // 4. access_token으로 네이버 사용자 정보 조회
    public NaverProfile getProfile(String accessToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", "Bearer " + accessToken);
        HttpEntity<Void> request = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                userInfoUri,
                HttpMethod.GET,
                request,
                String.class
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RestApiException(AuthErrorStatus.NAVER_PROFILE_REQUEST_FAIL);
        }

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode profileNode = objectMapper.readTree(response.getBody()).get("response");
            return NaverProfile.builder()
                    .id(profileNode.get("id").asText())
                    .name(profileNode.path("name").asText("이름 미등록"))
                    .phoneNum(profileNode.path("mobile").asText("전화번호 미등록"))
                    .build();
        } catch (Exception e) {
            throw new RestApiException(AuthErrorStatus.NAVER_PROFILE_PARSING_FAIL);
        }
    }

    // NaverProfile DTO
    @lombok.Builder
    @lombok.Getter
    public static class NaverProfile {
        private final String id;
        private final String name;
        private final String phoneNum;
    }
}