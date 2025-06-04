package nilo.gridam.config;

import lombok.RequiredArgsConstructor;
import nilo.gridam.global.auth.config.JwtAccessDeniedHandler;
import nilo.gridam.global.auth.config.JwtAuthenticationEntryPoint;
import nilo.gridam.global.auth.config.JwtAuthenticationFilter;
import nilo.gridam.global.auth.config.JwtSecurityConfig;
import nilo.gridam.global.auth.util.JwtTokenProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity // 스프링 시큐리티 필터가 스프링 필터체인에 등록됨.
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final RedisTemplate<String, String> redisTemplate;
    private final CorsConfigurationSource corsConfigurationSource;

    public static final String[] ALLOWED_URLS = {
            "/swagger-ui/**",
            "/swagger-resources/**",
            "/v3/api-docs/**",
            "/api/auth/**",
            "/api/analysis/**",
            "/api/emotion-stat/**",
            "/api/word-cloud/**", // FastAPI 결과를 받는 경로 전체 허용 TODO: 추후 삭제
            "/api/image/save" // 크롤링 접근 허용
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // TODO: CORS 설정을 추가해야 함
        http.cors(AbstractHttpConfigurer::disable);
        // csrf 토큰 없이 요청하면 해당 요청을 막기 때문에 잠깐 비활성화
        http.csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource))

                // Exception Handling 설정
                .exceptionHandling(exception -> exception
                        .accessDeniedHandler(jwtAccessDeniedHandler)
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint))

                // 인증절차 설정 시작 => 특정 URL에 대한 권한 설정
                .authorizeHttpRequests(requests -> requests
                        // 허용된 URL에 대한 권한 설정
                        .requestMatchers(ALLOWED_URLS).permitAll()
                        // 관리자(ROLE_ADMIN)만 접근 허용
                        .requestMatchers("/api/admin/**").hasAnyAuthority("ROLE_ADMIN")
                        // 로그인한 사용자(ROLE_USER)만 접근 허용
                        .requestMatchers("/api/user/**").hasAnyAuthority("ROLE_USER")
                        // 나머지 요청은 인증된 사용자에게만 접근 허용
                        .anyRequest().authenticated())
                // 세션 관리 설정 (Stateless)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // (버전에 따라 변경된 부분) 기본 로그인 폼을 사용하지 않도록 설정
                .formLogin(AbstractHttpConfigurer::disable)

                // 로그아웃은 아래 코드 말고 따로 설정
                .logout(LogoutConfigurer::permitAll)

                // JWT 필터 적용
                .with(new JwtSecurityConfig(jwtTokenProvider, redisTemplate), config -> {
                });;   // 로그아웃 허용

        http.addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider, redisTemplate), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
