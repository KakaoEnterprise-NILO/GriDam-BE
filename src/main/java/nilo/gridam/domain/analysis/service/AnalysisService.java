package nilo.gridam.domain.analysis.service;

import nilo.gridam.domain.analysis.dto.AnalysisRequestDto;
import nilo.gridam.domain.analysis.dto.AnalysisResponseDto;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface AnalysisService {
    void createAnalysis(UUID diaryId);
    AnalysisResponseDto.CreateAnalysis saveAnalysisResult(AnalysisRequestDto.CreateAnalysis request);
    AnalysisResponseDto.GetAnalysis getAnalysis(UUID diaryId);
}
