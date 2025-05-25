package nilo.gridam.domain.test;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.global.auth.entity.CustomUserDetails;
import nilo.gridam.global.auth.util.SecurityUtil;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class TestController {

    private final SecurityUtil securityUtil;
    private final RedisTemplate<String, String> redisTemplate;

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

    @PostMapping("/redisTest")
    @Operation(summary = "Redis 저장 테스트", description = "Redis에 데이터를 저장하는 테스트 API입니다.")
    public ResponseEntity<?> addRedisKey(@RequestBody ViewInfoModel vo) {
        ValueOperations<String, String> valueOperations = redisTemplate.opsForValue();
        valueOperations.set(vo.getCallId(), vo.getOpenedAt());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/redisTest/{key}")
    @Operation(summary = "Redis 조회 테스트", description = "Redis에 저장된 데이터를 가져오는 테스트 API입니다.")
    public ResponseEntity<?> getRedisKey(@PathVariable String key) {
        ValueOperations<String, String> valueOperations = redisTemplate.opsForValue();
        String value = valueOperations.get(key);
        return new ResponseEntity<>(value, HttpStatus.OK);
    }
}
