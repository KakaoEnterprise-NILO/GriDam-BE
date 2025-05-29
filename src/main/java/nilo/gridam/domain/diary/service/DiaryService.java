package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public interface DiaryService {

    DiaryResponseDto.CreateDiary createDiary(DiaryRequestDto.CreateDiary request, UUID userId, MultipartFile image) throws IOException;

    public DiaryResponseDto.GetDiary getDiary(UUID userId, LocalDate date);

    public List<DiaryResponseDto.GetDiaryListItem> getDiaryList(UUID userId);
}
