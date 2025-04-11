package nilo.gridam.global.auth.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.auth.entity.CustomUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String userID) throws UsernameNotFoundException {
        return userRepository.findByUserID(userID)
                .map(this::createUserDetails)
                .orElseThrow(() -> new UsernameNotFoundException(userID + " -> 데이터베이스에서 찾을 수 없습니다."));
    }

    // DB 에 User 값이 존재한다면 UserDetails 객체로 만들어서 리턴
    private UserDetails createUserDetails(User user) {
        return new CustomUserDetails(user);
    }
}