package nilo.gridam.domain.analysis.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.analysis.dto.AnalysisRequestDto;
import nilo.gridam.domain.analysis.dto.AnalysisResponseDto;
import nilo.gridam.domain.analysis.service.AnalysisService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/analysis")
@Tag(name = "analysis", description = "심리분석 API 입니다.")
public class AnalysisController {
    private final AnalysisService analysisService;

    @PostMapping("/{diaryId}/ai")
    public ApiResponse<Void> createAnalysis(@PathVariable UUID diaryId) {
        analysisService.createAnalysis(diaryId);
        return ApiResponse.onSuccess(null);
    }

    @PostMapping("/result")
    public ApiResponse<AnalysisResponseDto.CreateAnalysis> saveAnalysisResult(@RequestBody AnalysisRequestDto.CreateAnalysis request) {
        log.debug("분석 결과 저장 시작: {}", request.getContent());
        return ApiResponse.onSuccess(analysisService.saveAnalysisResult(request));
    }

    @GetMapping("/{diaryId}/ai")
    public ApiResponse<AnalysisResponseDto.GetAnalysis> getAnalysis(@PathVariable UUID diaryId) {
        return ApiResponse.onSuccess(analysisService.getAnalysis(diaryId));
    }
}
