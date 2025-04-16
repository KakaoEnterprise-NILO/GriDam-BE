package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.User;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsById(@NotNull UUID userId);
    boolean existsByUserID(String userID);
    Optional<User> findByUserID(String userID);
    boolean existsByPhoneNum(String phoneNum);
}
