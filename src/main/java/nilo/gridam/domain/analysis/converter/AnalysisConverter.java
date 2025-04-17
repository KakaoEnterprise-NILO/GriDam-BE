package nilo.gridam.domain.analysis.converter;

import nilo.gridam.domain.analysis.dto.AnalysisRequestDto;
import nilo.gridam.domain.analysis.dto.AnalysisResponseDto;
import nilo.gridam.domain.analysis.entity.Analysis;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.Image;

public class AnalysisConverter {
    public static AnalysisResponseDto.GetAnalysis toGetDto(Analysis analysis) {
        return AnalysisResponseDto.GetAnalysis.builder()
                .id(analysis.getId())
                .analysis(analysis.getAnalysis())
                .build();
    }

    public static AnalysisResponseDto.CreateAnalysis toSaveDto(Analysis analysis) {
        return AnalysisResponseDto.CreateAnalysis.builder()
                .id(analysis.getId())
                .analysis(analysis.getAnalysis())
                .build();
    }

    public static Analysis toEntity(AnalysisRequestDto.CreateAnalysis request) {
        return Analysis.builder()
                .analysis(request.getContent())
                .build();

    }
}
