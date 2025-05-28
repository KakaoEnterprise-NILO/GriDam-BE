package nilo.gridam.domain.community.repository;

import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FeedRepository extends JpaRepository<Feed, Long> {
    List<Feed> findAllByUser(User user);

    Optional<Feed> findByIdAndUser(Long feedId, User user);

    // Find all feeds by userId (UUID)
    List<Feed> findAllByUserId(UUID userId);

    // Find all public feeds by userId (UUID)
    List<Feed> findAllByUserIdAndIsPublicTrue(UUID userId);
}
