package nilo.gridam.global.auth.util;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Repository
public class SmsRepository {
    private final String PREFIX = "sms:"; // Redis 키에 사용할 접두사
    private final RedisUtil redisUtil;

    // SMS 인증 정보를 생성하는 메서드
    public void createSmsCertification(String phone, String code){
        int LIMIT_TIME = 5 * 60; // 인증 코드의 유효 시간(초), 5분 설정
        redisUtil.save(PREFIX + phone, code, Duration.ofSeconds(LIMIT_TIME).getSeconds()); // Redis에 인증 코드 저장
    }

    // SMS 인증 정보를 가져오는 메서드
    public String getSmsCertification(String phone){
        return redisUtil.findByKey(PREFIX + phone); // Redis에서 인증 코드 가져옴
    }

    // SMS 인증 정보를 삭제하는 메서드
    public void deleteSmsCertification(String phone){
        redisUtil.delete(PREFIX + phone); // Redis에서 인증 코드 삭제
    }

    // 해당 키가 존재하는지 확인하는 메서드
    public boolean hasKey(String phone){
        return redisUtil.hasKey(PREFIX + phone); // Redis에서 키의 존재 여부 확인
    }

    // SMS 발송 잠금을 설정하는 메서드
    public void setSendLock(String phoneNum, long seconds) {
        redisUtil.save("sms:lock:" + phoneNum, "locked", seconds, TimeUnit.SECONDS);
    }

    // SMS 발송 잠금을 해제하는 메서드
    public boolean hasSendLock(String phoneNum) {
        return redisUtil.hasKey("sms:lock:" + phoneNum);
    }
}
