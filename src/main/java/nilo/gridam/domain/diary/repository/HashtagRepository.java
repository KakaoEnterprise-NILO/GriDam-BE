package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.entity.Hashtag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HashtagRepository extends JpaRepository<Hashtag, Long> {

    boolean existsByTagName(String tagName);

    Optional<Hashtag> findByTagName(String tagName);
}
