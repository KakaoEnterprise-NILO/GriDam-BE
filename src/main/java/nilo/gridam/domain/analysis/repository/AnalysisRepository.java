package nilo.gridam.domain.analysis.repository;

import nilo.gridam.domain.analysis.entity.Analysis;
import nilo.gridam.domain.diary.entity.Diary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AnalysisRepository extends JpaRepository<Analysis, UUID> {
    boolean existsByDiary(Diary diary);
    Optional<Analysis> findByDiary(Diary diary);
}
