package nilo.gridam.global.auth.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.UserConverter;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.code.AuthErrorStatus;
import nilo.gridam.global.auth.entity.CustomUserDetails;
import nilo.gridam.global.auth.util.JwtTokenProvider;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.util.KakaoUtil;
import nilo.gridam.global.auth.util.NaverUtil;
import nilo.gridam.global.auth.util.RedisUtil;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final RedisUtil redisUtil;
    private final NaverUtil naverUtil;
    private final KakaoUtil kakaoUtil;

    @Override
    public UserResponseDto.SignUp signUp(UserRequestDto.SignUp request) {
        if (userRepository.existsByLoginId(request.getLoginId())) {
            throw new RestApiException(UserErrorStatus.ALREADY_EXIST_USER);
        }

        User user = UserConverter.toUser(request, passwordEncoder);
        return UserConverter.toSignUpDto(userRepository.save(user));
    }

    @Override
    public JwtToken login(UserRequestDto.Login request) {
        
        // 1. Login ID/PW 를 기반으로 AuthenticationToken 생성
        UsernamePasswordAuthenticationToken authenticationToken = UserConverter.toAuthentication(request);

        // 2. 실제로 검증 (사용자 비밀번호 체크) 이 이루어지는 부분
        //    authenticate 메서드가 실행이 될 때 CustomUserDetailsService 에서 만들었던 loadUserByUsername 메서드가 실행됨
        Authentication authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);

        // 3. 인증 정보를 기반으로 JWT 토큰 생성
        JwtToken jwtToken = jwtTokenProvider.generateToken(authentication);

        // 4. RefreshToken 저장 (redis)
        redisUtil.save(request.getLoginId(), jwtToken.getRefreshToken());

        // 5. 토큰 발급
        return jwtToken;
    }

    @Override
    public String getNaverLoginUri() {
        return naverUtil.getNaverLoginUri();
    }

    @Override
    public JwtToken loginByNaver(String code, String state) {
        // 1. state 검증 및 삭제
        naverUtil.validateAndDeleteState(state);

        // 2. access_token 발급
        String accessToken = naverUtil.getAccessToken(code, state);

        // 3. 네이버 사용자 정보 조회
        NaverUtil.NaverProfile profile = naverUtil.getProfile(accessToken);

        // 4. 회원 등록/조회
        User user = userRepository.findBySocialTypeAndSocialKey(SocialType.NAVER, profile.getId())
                .orElseGet(() -> userRepository.save(
                        UserConverter.toUserByNaver(profile)
                ));

        // 5. JWT 발급
        Authentication auth = new UsernamePasswordAuthenticationToken(
                new CustomUserDetails(user),
                null,
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );
        JwtToken jwtToken = jwtTokenProvider.generateToken(auth);

        // 6. RefreshToken 저장
        redisUtil.save(user.getLoginId(), jwtToken.getRefreshToken());

        return jwtToken;
    }

    @Override
    public String getKakaoLoginUri() {
        return kakaoUtil.getKakaoLoginUri();
    }

    @Override
    public JwtToken loginByKakao(String code, String state) {
        // 1. state 검증 및 삭제
        kakaoUtil.validateAndDeleteState(state);

        // 2. access_token 발급
        String accessToken = kakaoUtil.getAccessToken(code, state);

        // 3. 카카오 프로필 조회
        KakaoUtil.KakaoProfile profile = kakaoUtil.getProfile(accessToken);

        // 4. 회원 등록/조회
        User user = userRepository.findBySocialTypeAndSocialKey(SocialType.KAKAO, profile.getId())
                .orElseGet(() -> userRepository.save(
                        UserConverter.toUserByKakao(profile)
                ));

        // 5. JWT 발급
        Authentication auth = new UsernamePasswordAuthenticationToken(
                new CustomUserDetails(user),
                null,
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );
        JwtToken jwtToken = jwtTokenProvider.generateToken(auth);

        // 6. RefreshToken 저장
        redisUtil.save(user.getLoginId(), jwtToken.getRefreshToken());

        return jwtToken;
    }

    @Override
    public JwtToken reissue(TokenRequestDto request) {
        // 1. Access Token에서 User ID 추출
        Authentication authentication = jwtTokenProvider.getAuthentication(request.getAccessToken());
        String loginId = authentication.getName();

        // 2. Redis에서 User ID 기반으로 저장된 Refresh Token 조회
        String storedRefreshToken = redisUtil.findByKey(loginId);
        if (storedRefreshToken == null) {
            throw new RestApiException(UserErrorStatus.ALREADY_LOGOUT);
        }

        // 3. 요청된 Refresh Token과 Redis에 저장된 값 비교
        if (!storedRefreshToken.equals(request.getRefreshToken())) {
            throw new RestApiException(AuthErrorStatus.INVALID_TOKEN_INFO);
        }

        // 4. 새로운 토큰 생성 (Access & Refresh)
        return jwtTokenProvider.reissueAccessToken(request.getRefreshToken());
    }

    @Override
    public String logout(UserRequestDto.Logout request){
        if (!jwtTokenProvider.validateToken(request.getAccessToken())){
            throw new RestApiException(AuthErrorStatus.INVALID_TOKEN);
        }

        Authentication authentication = jwtTokenProvider.getAuthentication(request.getAccessToken());

        redisUtil.delete(authentication.getName());

        Long expiration = jwtTokenProvider.getExpiration(request.getAccessToken());
        redisUtil.logout(request.getAccessToken(), expiration);

        return "성공적으로 로그아웃 되었습니다.";
    }
}
