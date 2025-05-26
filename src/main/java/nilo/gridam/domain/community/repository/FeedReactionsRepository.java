package nilo.gridam.domain.community.repository;

import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.community.entity.FeedReactions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FeedReactionsRepository extends JpaRepository<FeedReactions, Long> {
    Optional<FeedReactions> findByFeedIdAndUserId(Long feedId, UUID userId);
}
