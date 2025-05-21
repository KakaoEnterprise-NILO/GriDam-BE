package nilo.gridam.global.auth.entity;

import lombok.Getter;
import nilo.gridam.domain.enums.BanDuration;
import nilo.gridam.domain.user.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // User의 role을 Spring Security의 GrantedAuthority로 변환
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getUsername() {
        return user.getLoginId();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public boolean isAccountNonExpired() {
        // 계정 만료 여부 확인 로직 (여기서는 항상 true 반환)
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // 계정 잠금 여부 확인 (BanDuration이 NONE이 아니면 잠긴 것으로 간주)
        return user.getBanDuration() == BanDuration.NONE;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // 비밀번호 만료 여부 확인 로직 (여기서는 항상 true 반환)
        return true;
    }

    @Override
    public boolean isEnabled() {
        // 계정 활성화 여부 확인 로직 (여기서는 항상 true 반환)
        return true;
    }

    // 추가 메서드: 사용자의 이름을 반환
    public String getName() {
        return user.getNickname();
    }
}