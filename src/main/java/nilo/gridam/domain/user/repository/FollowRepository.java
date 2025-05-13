package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Follow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FollowRepository extends JpaRepository<Follow, Long> {

    boolean existsByFollowingIdAndFollowerId(UUID followingId, UUID followerId);

}
