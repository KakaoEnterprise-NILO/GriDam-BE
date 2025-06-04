package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.service.EmotionStatService;
import nilo.gridam.domain.diary.dto.EmotionStatRequestDto;
import nilo.gridam.domain.diary.dto.EmotionStatResponseDto;
import nilo.gridam.domain.diary.entity.EmotionStat;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/emotion-stat")
@RequiredArgsConstructor
@Tag(name = "emotion-stat", description = "감정 통계 관련 API입니다.")
public class EmotionStatController {

    private final EmotionStatService emotionStatService;
    private final SecurityUtil securityUtil;

    @Operation(summary = "감정 통계 저장", description = "감정 통계를 저장합니다.")
    @PostMapping
    public ApiResponse<EmotionStat> saveEmotionStat(@RequestBody EmotionStatRequestDto emotionStatRequestDto) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionStatService.save(userId, emotionStatRequestDto));
    }

    @Operation(summary = "감정 통계 삭제", description = "감정 통계를 삭제합니다.")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteEmotionStat(@PathVariable String id) {
        emotionStatService.deleteById(id);
        return ApiResponse.onSuccess(null);
    }

    @Operation(summary = "특정 기간 동안의 감정 통계 조회", description = "특정 기간(from~to) 동안의 감정 통계를 조회합니다.")
    @GetMapping("/period")
    public ApiResponse<List<EmotionStatResponseDto.Period>> getEmotionStatsForPeriod(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionStatService.getEmotionStatsForPeriod(userId, from, to));
    }

    @Operation(summary = "월별 감정 통계 조회", description = "한달간 감정 통계를 조회합니다.")
    @GetMapping("/monthly")
    public ApiResponse<EmotionStatResponseDto.GetEmotionStatsByMonth> getEmotionStatsByMonth(
            @RequestParam int year,
            @RequestParam int month
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionStatService.getEmotionStatsByMonth(userId, year, month));
    }

    @Operation(summary = "요일 마다의 감정 평균 조회", description = "요일 마다의 감정 평균을 조회합니다.")
    @GetMapping("/day-avg")
    public ApiResponse<List<EmotionStatResponseDto.DayAvg>> getDayAverage() {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionStatService.getDayAverage(userId));
    }

    @Operation(summary = "최근 7일간 감정 편향 조회", description = "최근 7일간의 감정 편향을 조회합니다.")
    @GetMapping("/weekly-bias")
    public ApiResponse<EmotionStatResponseDto.WeeklyBias> getWeeklyBias() {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(emotionStatService.getWeeklyBias(userId));
    }





}
