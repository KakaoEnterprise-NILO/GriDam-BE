package nilo.gridam.domain.community.repository;

import nilo.gridam.domain.community.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment, Long> {

//    // 게시글의 모든 댓글 조회 (대댓글 포함)
//    List<Comment> findByPostId(Long postId);
//
//    // 게시글의 최상위 댓글만 조회 (대댓글 제외)
//    List<Comment> findByPostIdAndUpperCommentIsNull(Long postId);
//
//    // 특정 댓글의 대댓글 조회
//    List<Comment> findByUpperCommentId(Long upperCommentId);
//
//    // 사용자의 모든 댓글 조회
//    List<Comment> findByUserId(Long userId);
//
//    // 댓글과 작성자 정보를 함께 조회
//    @Query("SELECT c FROM Comment c LEFT JOIN FETCH c.user WHERE c.id = :commentId")
//    Optional<Comment> findByIdWithUser(@Param("commentId") Long commentId);
//
//    // 게시글의 댓글 수 조회
//    long countByPostId(Long postId);
//
//    // 숨김 처리되지 않은 댓글만 조회
//    List<Comment> findByPostIdAndIsHiddenFalse(Long postId);
} 