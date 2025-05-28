package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.service.EmotionCardService;
import nilo.gridam.domain.user.dto.FollowResponseDto;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/EmotionCards")
@RequiredArgsConstructor
public class EmotionCardController {

    private final SecurityUtil securityUtil;
    private final EmotionCardService emotionCardService;

    @GetMapping("/")
    @Operation(summary = "내 카드 목록 조회 API", description = "내 카드 목록을 조회하는 API 입니다.")
    public ApiResponse<EmotionCardResponseDto.EmotionCardList> getEmotionCardList(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "9") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionCardService.getEmotionCardList(userId, cursor, size));
    }
}
