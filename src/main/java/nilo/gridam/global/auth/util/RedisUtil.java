package nilo.gridam.global.auth.util;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class RedisUtil {

    private final RedisTemplate<String, String> redisTemplate;

    // 기존 메서드는 유지
    public void save(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }

    // 만료 시간이 있는 새로운 메서드 추가
    public void save(String key, String value, Long expiration) {
        redisTemplate.opsForValue().set(key, value, expiration, TimeUnit.SECONDS);
    }

    // 선택적: 시간 단위까지 지정할 수 있는 메서드 추가
    public void save(String key, String value, Long expiration, TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, expiration, timeUnit);
    }

    public String findByKey(String key) {
        ValueOperations<String, String> valueOperations = redisTemplate.opsForValue();
        return valueOperations.get(key);
    }

    public void delete(String loginId) {
        if (Boolean.TRUE.equals(redisTemplate.hasKey(loginId))) {
            redisTemplate.delete(loginId);
        }
    }

    public void logout(String accessToken, Long expiration) {
        redisTemplate.opsForValue().set(accessToken,"logout", expiration, TimeUnit.MILLISECONDS);
    }

    public boolean hasKey(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    // state 저장 (예: 5분 TTL)
    public void saveState(String state) {
        redisTemplate.opsForValue().set("naver:oauth:state:" + state, "Y", 5, TimeUnit.MINUTES);
    }

    // state 유효성 검증
    public boolean existsState(String state) {
        return redisTemplate.hasKey("naver:oauth:state:" + state);
    }

    // state 삭제
    public void deleteState(String state) {
        redisTemplate.delete("naver:oauth:state:" + state);
    }
}