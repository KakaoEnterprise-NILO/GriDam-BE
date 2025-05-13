package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Follow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FollowRepository extends JpaRepository<Follow, Long>, FollowCustomRepository {

    boolean existsByUserIdAndTargetId(UUID userId, UUID targetId);

    Optional<Follow> findByUserIdAndTargetId(UUID userId, UUID targetId);

    int countByTargetId(UUID userId); // 팔로워 수

    int countByUserId(UUID userId); // 팔로잉 수
}
