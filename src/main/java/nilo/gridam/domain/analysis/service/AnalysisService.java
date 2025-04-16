package nilo.gridam.domain.analysis.service;

import nilo.gridam.domain.analysis.dto.AnalysisRequestDto;
import nilo.gridam.domain.analysis.dto.AnalysisResponseDto;
import nilo.gridam.domain.analysis.entity.Analysis;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import nilo.gridam.global.exception.RestApiException;
import nilo.gridam.global.exception.code.status.GlobalErrorStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface AnalysisService {
    public void createAnalysis(UUID diaryId);
    public AnalysisResponseDto.CreateAnalysis saveAnalysisResult(AnalysisRequestDto.CreateAnalysis request);
    public AnalysisResponseDto.GetAnalysis getAnalysis(UUID diaryId);
}
