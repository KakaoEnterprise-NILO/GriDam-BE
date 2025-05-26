package nilo.gridam.domain.community.repository;

import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.CommentLikes;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CommentLikesRepository extends JpaRepository<CommentLikes, Long> {
    boolean existsByUserAndComment(User user, Comment comment);

    Optional<CommentLikes> findByUserAndComment(User user, Comment comment);
}
