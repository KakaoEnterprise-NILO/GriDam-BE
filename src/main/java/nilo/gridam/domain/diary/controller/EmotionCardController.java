package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.service.EmotionCardService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/emotion-card")
@Tag(name = "emotion-card", description = "감성카드 API 입니다.")
public class EmotionCardController {
    private final EmotionCardService emotionCardService;
    private final SecurityUtil securityUtil;

    @GetMapping("/date")
    @Operation(summary = "감정 카드 조회 API", description = "날짜를 기반으로 감정 카드 정보를 조회합니다.(ex: 2025-05-27), 캘린더 뷰에서 사용")
    public ApiResponse<EmotionCardResponseDto.getEmotionCard> getEmotionCard(
            @RequestParam LocalDate date
    ) {
        return ApiResponse.onSuccess(emotionCardService.getEmotionCard(date));
    }

    @GetMapping("/download")
    @Operation(summary = "감성 카드 이미지 다운로드 API", description = "감성 카드 ID를 기반으로 카드 이미지를 다운로드합니다.")
    public ApiResponse<EmotionCardResponseDto.getEmotionCardImage> getEmotionCardImage(
            @RequestParam("cardId") Long emotionCardId
    ) {
        UUID userId = securityUtil.getCurrentUserId();

        return ApiResponse.onSuccess(emotionCardService.getEmotionCardImage(emotionCardId, userId));
    }
}
