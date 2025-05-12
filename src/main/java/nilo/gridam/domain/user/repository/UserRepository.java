package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.enums.SocialType;
import nilo.gridam.domain.user.entity.User;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsById(@NotNull UUID loginId);
    boolean existsByLoginId(String loginId);
    Optional<User> findByLoginId(String loginId);
    boolean existsByPhoneNum(String phoneNum);
    Optional<User> findBySocialTypeAndSocialKey(SocialType socialType, String socialKey);
}
