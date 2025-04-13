package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface DiaryService {

    DiaryResponseDto.detailResponse createDiary(DiaryRequestDto.Write request);

    void deleteDiary(UUID diaryId);

    DiaryResponseDto.detailResponse updateDiary(UUID diaryId, DiaryRequestDto.Write request);

    DiaryResponseDto.detailResponse getDiary(UUID diaryId);

    DiaryResponseDto.ListResponse getDiaryListByChild(UUID childId, Pageable pageable);

    List<DiaryResponseDto.detailResponse> getRecentDiaries();
}
