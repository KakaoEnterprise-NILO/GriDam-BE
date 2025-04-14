package nilo.gridam.domain.diary.repository;

import io.lettuce.core.dynamic.annotation.Param;
import nilo.gridam.domain.diary.entity.Diary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface DiaryRepository extends JpaRepository<Diary, UUID> {

    // 페이징 적용된 아이의 일기 목록 조회
    @Query("SELECT d FROM Diary d WHERE d.child.user.id = :childId")
    Page<Diary> findByChildUserId(@Param("childId") UUID childId, Pageable pageable);


    @Query("SELECT d FROM Diary d ORDER BY d.createdAt DESC LIMIT 10")
    List<Diary>findTop10OrderByCreatedAtDesc();
}
