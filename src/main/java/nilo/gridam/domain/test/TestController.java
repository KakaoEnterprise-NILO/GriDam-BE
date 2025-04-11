package nilo.gridam.domain.test;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.global.auth.entity.CustomUserDetails;
import nilo.gridam.global.auth.util.SecurityUtil;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class TestController {

    private final SecurityUtil securityUtil;

    //Get 요청으로 api 테스트
    @GetMapping
    @Operation(summary = "API 작동 테스트", description = "API가 정상적으로 작동하는지 확인하는 테스트 API입니다.")
    public String test() {
        return "test ok";
    }

    @GetMapping("/jwt")
    @Operation(summary = "Jwt 인증 테스트", description = "JWT 인증이 정상적으로 작동하는지 확인하는 테스트 API입니다.")
    public String testJwt() {
        // SecurityContext 에 저장된 유저 정보 가져오기
        UUID userId = securityUtil.getCurrentUserId();
        return "test ok! id : " + userId.toString();
    }
}
