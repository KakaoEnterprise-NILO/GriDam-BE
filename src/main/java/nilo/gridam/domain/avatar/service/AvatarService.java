package nilo.gridam.domain.avatar.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.avatar.code.AvatarErrorStatus;
import nilo.gridam.domain.avatar.dto.AvatarRequestDto;
import nilo.gridam.domain.avatar.dto.AvatarResponseDto;
import nilo.gridam.global.auth.config.FastApiConfig;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AvatarService {

    private final FastApiConfig fastApiConfig;

    public AvatarResponseDto.GenerateAvatar generateAvatar(AvatarRequestDto.GenerateAvatar avatarRequest) {

        String fastApiEndpoint = fastApiConfig.getEndpoint()+"/generate_avatar";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AvatarRequestDto.GenerateAvatar> requestEntity = new HttpEntity<>(avatarRequest, headers);

        ResponseEntity<AvatarResponseDto.GenerateAvatar> exchange = restTemplate.exchange(fastApiEndpoint, HttpMethod.POST, requestEntity, AvatarResponseDto.GenerateAvatar.class);

        if (exchange.getStatusCode() == HttpStatus.OK) {
            return exchange.getBody();
        } else {
            throw new RestApiException(AvatarErrorStatus.AVATAR_GENERATE_FAIL);
        }
    }
}
