package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.service.DiaryService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/diary")
@Tag(name = "diary", description = "일기 API 입니다.")
public class DiaryController {

    private final DiaryService diaryService;
    private final SecurityUtil securityUtil;

    @Operation(summary = "일기 작성 API", description = "일기를 작성하고, 내용을 토대로 감정을 분석하는 API 입니다.")
    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ApiResponse<DiaryResponseDto.WriteDiary> createDiary(
            @RequestPart(value = "image", required = false) MultipartFile image,
            @RequestPart @Valid DiaryRequestDto.CreateDiary request) throws IOException {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.writeDiary(request, userId, image));
    }

    @Operation(summary = "카드 재생성 API", description = "기존에 저장한 일기 및 카드를 삭제 후 재생성하는 API 입니다.")
    @PatchMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ApiResponse<DiaryResponseDto.WriteDiary> regenerateCard(
            @RequestPart(value = "image", required = false) MultipartFile image,
            @RequestParam("diaryId") UUID diaryId,
            @RequestPart @Valid DiaryRequestDto.CreateDiary request) throws IOException {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.rewriteDiary(request, userId, image, diaryId));
    }

    @Operation(summary = "일기 조회 API", description = "지정한 날짜에 해당하는 일기를 조회합니다.")
    @GetMapping
    public ApiResponse<DiaryResponseDto.GetDiary> getDiary(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.getDiary(userId, date));
    }

    @Operation(summary = "홈 화면 일기 목록 조회 API", description = "로그인한 사용자의 일기 목록을 최신 순으로 조회합니다.")
    @GetMapping("/list")
    public ApiResponse<List<DiaryResponseDto.GetDiaryListItem>> getDiaryList() {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.getDiaryList(userId));
    }

    @Operation(summary = "일기 삭제 API", description = "일기를 삭제하는 API 입니다.(연관된 감성 카드 및 해시태그도 함께 삭제됩니다.)")
    @DeleteMapping("/{diaryId}")
    public ApiResponse<String> deleteDiary(@PathVariable UUID diaryId) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.deleteDiary(diaryId, userId));
    }
}