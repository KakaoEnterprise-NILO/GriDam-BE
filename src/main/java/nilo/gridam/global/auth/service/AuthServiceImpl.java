package nilo.gridam.global.auth.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.converter.UserConverter;
import nilo.gridam.domain.user.dto.UserRequestDto;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.util.JwtTokenProvider;
import nilo.gridam.global.auth.dto.JwtToken;
import nilo.gridam.global.auth.dto.TokenRequestDto;
import nilo.gridam.global.auth.entity.RefreshToken;
import nilo.gridam.global.auth.repository.RefreshTokenRepository;
import nilo.gridam.global.exception.RestApiException;
import nilo.gridam.global.exception.code.status.GlobalErrorStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public UserResponseDto.SignUp parentSignUp(UserRequestDto.ParentSignUp request) {
        if (userRepository.existsByUserID(request.getUserID())) {
            throw new RestApiException(GlobalErrorStatus.ALREADY_EXIST_USER);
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

        // 4. RefreshToken 저장
        RefreshToken refreshToken = RefreshToken.builder()
                .key(authentication.getName())
                .value(jwtToken.getRefreshToken())
                .build();

        refreshTokenRepository.save(refreshToken);

        // 5. 토큰 발급
        return jwtToken;
    }

    @Override
    public JwtToken reissue(TokenRequestDto request) {
        // 1. Refresh Token 검증
        if (!jwtTokenProvider.validateToken(request.getRefreshToken())) {
            throw new RestApiException(GlobalErrorStatus.INVALID_TOKEN);
        }

        // 2. Access Token 에서 User ID 가져오기
        Authentication authentication = jwtTokenProvider.getAuthentication(request.getAccessToken());

        // 3. 저장소에서 User ID 를 기반으로 Refresh Token 값 가져옴
        RefreshToken refreshToken = refreshTokenRepository.findByKey(authentication.getName())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._ALREADY_LOGOUT));

        // 4. Refresh Token 일치하는지 검사
        if (!refreshToken.getValue().equals(request.getRefreshToken())) {
            throw new RestApiException(GlobalErrorStatus.INVALID_TOKEN_INFO);
        }

        // 5. 새로운 토큰 생성
        JwtToken jwtToken = jwtTokenProvider.generateToken(authentication);

        // 6. 저장소 정보 업데이트
        RefreshToken newRefreshToken = refreshToken.updateValue(jwtToken.getRefreshToken());
        refreshTokenRepository.save(newRefreshToken);

        // 토큰 발급
        return jwtToken;
    }
}
