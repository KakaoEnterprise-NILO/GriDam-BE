package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public interface DiaryService {

    public DiaryResponseDto.GetDiary getDiary(UUID userId, LocalDate date);

    DiaryResponseDto.WriteDiary writeDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image) throws IOException;

    DiaryResponseDto.WriteDiary rewriteDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image, UUID diaryId) throws IOException;

    DiaryResponseDto.CreateDiary generateCard(Diary diary);
  
    public List<DiaryResponseDto.GetDiaryListItem> getDiaryList(UUID userId);
}
