package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.service.WordCloudService;
import nilo.gridam.domain.diary.dto.WordCloudResponseDTO;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/word-cloud")
@RequiredArgsConstructor
@Tag(name = "word-cloud", description = "워드 클라우드 관련 API입니다.")
public class WordCloudController {

    private final WordCloudService wordCloudService;
    private final SecurityUtil securityUtil;

    @PostMapping("/generate/{userId}")
    @Operation(summary = "워드 클라우드 생성", description = "워드 클라우드를 생성하고 저장합니다.")
    public ApiResponse<WordCloudResponseDTO> generateWordCloud(@PathVariable UUID userId) {
        return ApiResponse.onSuccess(wordCloudService.generateWordCloud(userId));
    }

    @GetMapping("")
    @Operation(summary = "워드 클라우드 불러오기", description = "사용자의 워드 클라우드를 가져옵니다.")
    public ApiResponse<WordCloudResponseDTO> getWordCloud() {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(wordCloudService.getWordCloud(userId));
    }
} 