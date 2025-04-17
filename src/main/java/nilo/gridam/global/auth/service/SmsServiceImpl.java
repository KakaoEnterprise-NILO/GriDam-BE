package nilo.gridam.global.auth.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.UserConverter;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.code.AuthErrorStatus;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.util.JwtTokenProvider;
import nilo.gridam.global.auth.util.RedisUtil;
import nilo.gridam.global.auth.util.SmsCertificationUtil;
import nilo.gridam.global.auth.util.SmsRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class SmsServiceImpl implements SmsService {
    private final SmsCertificationUtil smsCertificationUtil;
    private final SmsRepository smsRepository; // SMS 인증 정보를 Redis에 저장하기 위한 레포지토리
    private final UserRepository userRepository; // 사용자 정보를 저장하기 위한 레포지토리

    @Override // SmsService 인터페이스 메서드 구현
    public UserResponseDto.SmsAuth sendSms(UserRequestDto.SmsAuth request) {
        String phoneNum = request.getPhoneNum().replaceAll("-", ""); // request 에서 전화번호를 가져온다.

        if (userRepository.existsByPhoneNum(phoneNum)) { // 이미 가입된 번호인지 확인
            throw new RestApiException(UserErrorStatus.ALREADY_EXIST_USER); // 가입된 번호일 경우 예외를 던짐
        }

        // 1분 이내 중복 발송 차단
        if (smsRepository.hasSendLock(phoneNum)) {
            throw new RestApiException(AuthErrorStatus.SMS_SEND_LIMIT); // "1분 이내 재발송 불가" 등 커스텀 에러
        }

        String certificationCode = Integer.toString((int)(Math.random() * (999999 - 100000 + 1)) + 100000); // 6자리 인증 코드를 랜덤으로 생성
        smsCertificationUtil.sendSMS(phoneNum, certificationCode); // SMS 인증 유틸리티를 사용하여 SMS 발송
        smsRepository.createSmsCertification(phoneNum, certificationCode); // 인증 코드를 Redis에 저장

        smsRepository.setSendLock(phoneNum, 30); // Redis에 발송 잠금을 설정하여 1분 동안 재발송 방지

        return UserConverter.toSmsAuthDto(request); // UserConverter를 사용하여 UserResponseDto.SmsAuth 객체로 변환하여 반환
    }

    @Override // SmsService 인터페이스의 메서드를 구현
    public UserResponseDto.SmsVerify verifyCode(UserRequestDto.SmsVerify request) {
        String phoneNum = request.getPhoneNum().replaceAll("-", ""); // 전화번호에서 '-' 제거
        if (isVerify(phoneNum, request.getCertificationCode())) { // 인증 코드 검증
            smsRepository.deleteSmsCertification(phoneNum); // 검증이 성공하면 Redis에서 인증 코드 삭제
            return UserConverter.toSmsVerifyDto(true); // 인증 성공 반환
        } else {
            smsRepository.deleteSmsCertification(phoneNum); // 인증 실패 시 Redis에서 인증 코드 삭제
            throw new RestApiException(AuthErrorStatus.SMS_AUTH_FAIL); // 인증 실패 시 예외 던짐
        }
    }

    // 전화번호와 인증 코드를 검증하는 메서드
    private boolean isVerify(String phoneNum, String certificationCode) {
        phoneNum = phoneNum.replaceAll("-", ""); // 전화번호에서 '-' 제거
        return smsRepository.hasKey(phoneNum) && // 전화번호에 대한 키가 존재하고
                smsRepository.getSmsCertification(phoneNum).equals(certificationCode); // 저장된 인증 코드와 입력된 인증 코드가 일치하는지 확인
    }
}
