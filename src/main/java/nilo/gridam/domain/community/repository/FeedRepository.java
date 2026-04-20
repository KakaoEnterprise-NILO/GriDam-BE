package nilo.gridam.domain.community.repository;

import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    // Find all public feeds from followed users
    @Query("SELECT f FROM Feed f " +
           "JOIN Follow fl ON f.user.id = fl.target.id " +
           "WHERE fl.user.id = :userId AND f.isPublic = true " +
           "ORDER BY f.createdAt DESC")
    Page<Feed> findFeedsFromFollowedUsers(@Param("userId") UUID userId, Pageable pageable);
}
