package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public interface DiaryService {

    DiaryResponseDto.CreateDiary createDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image) throws IOException;

/*
    void deleteDiary(UUID diaryId);

    DiaryResponseDto.detailResponse updateDiary(UUID diaryId, DiaryRequestDto.Write request);

    DiaryResponseDto.detailResponse getDiary(UUID diaryId);

    DiaryResponseDto.ListResponse getDiaryListByChild(UUID childId, Pageable pageable);

    List<DiaryResponseDto.detailResponse> getRecentDiaries();*/
}
