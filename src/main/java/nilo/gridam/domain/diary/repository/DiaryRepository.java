package nilo.gridam.domain.diary.repository;

import nilo.gridam.domain.diary.entity.Diary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DiaryRepository extends JpaRepository<Diary, UUID> {

    int countByUserId(UUID userId);
}
