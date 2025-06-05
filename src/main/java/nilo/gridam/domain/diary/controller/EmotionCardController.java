package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.service.EmotionCardService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/emotion-cards")
@Tag(name = "emotion-card", description = "감성카드 API 입니다.")
public class EmotionCardController {

    private final SecurityUtil securityUtil;
    private final EmotionCardService emotionCardService;

    @GetMapping()
    @Operation(summary = "내 카드 목록 조회 API", description = "내 카드 목록을 조회하는 API 입니다.")
    public ApiResponse<EmotionCardResponseDto.EmotionCardList> getEmotionCardList(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "9") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionCardService.getEmotionCardList(userId, cursor, size, true));
    }

    @GetMapping("/{toUserId}")
    @Operation(summary = "상대방 카드 목록 조회 API", description = "상대방의 카드 목록을 조회하는 API 입니다.")
    public ApiResponse<EmotionCardResponseDto.EmotionCardList> getEmotionCardListByUserId(
            @PathVariable UUID toUserId,
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "9") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        return ApiResponse.onSuccess(emotionCardService.getEmotionCardList(toUserId, cursor, size, false));
    }

    @GetMapping("/date")
    @Operation(summary = "감정 카드 조회 API", description = "날짜를 기반으로 감정 카드 정보를 조회합니다.(ex: 2025-05-27), 캘린더 뷰에서 사용")
    public ApiResponse<EmotionCardResponseDto.getEmotionCard> getEmotionCard(
            @RequestParam LocalDate date
    ) {
        return ApiResponse.onSuccess(emotionCardService.getEmotionCard(date));
    }


    @GetMapping("/card-image")
    @Operation(summary = "감정 카드 이미지 조회 API", description = "감정 카드의 이미지를 조회합니다.")
    public ApiResponse<EmotionCardResponseDto.EmotionCardInfo> getEmotionCardImage(
            @RequestParam UUID diaryId
    ) {
        return ApiResponse.onSuccess(emotionCardService.getEmotionCardInfo(diaryId));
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
