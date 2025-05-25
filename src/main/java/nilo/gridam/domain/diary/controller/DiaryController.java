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
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/diaries")
@Tag(name = "diary", description = "일기 API 입니다.")
public class DiaryController {

    private final DiaryService diaryService;
    private final SecurityUtil securityUtil;

    @Operation(summary = "일기 작성 API", description = "일기를 작성하고, 내용을 토대로 감정을 분석하는 API 입니다.")
    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ApiResponse<DiaryResponseDto.CreateDiary> createDiary(
            @RequestPart(value = "image", required = false) MultipartFile image,
            @RequestPart @Valid DiaryRequestDto.CreateDiary request) throws IOException {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.createDiary(request, userId, image));
    }
/*
    @Operation(summary = "일기 삭제", description = "diaryId 를 통해 일기를 삭제합니다.")
    @DeleteMapping("/{diaryId}")
    public ApiResponse<Void> deleteDiary(@PathVariable UUID diaryId) {
        diaryService.deleteDiary(diaryId);
        return ApiResponse.onSuccess(null);
    }

    @Operation(summary = "일기 수정", description = "JWT를 통해 userId를 확인하고, diaryId를 통해 일기를 수정합니다.")
    @PatchMapping("/{diaryId}")
    public ApiResponse<DiaryResponseDto.detailResponse> updateDiary(
            @PathVariable UUID diaryId,
            @RequestBody DiaryRequestDto.Write request) {
        DiaryResponseDto.detailResponse response = diaryService.updateDiary(diaryId, request);
        return ApiResponse.onSuccess(response);
    }

    @Operation(summary = "일기 상세 조회", description = "diaryId를 통해 일기를 조회합니다.")
    @GetMapping("/detail/{diaryId}")
    public ApiResponse<DiaryResponseDto.detailResponse> getDiary(@PathVariable UUID diaryId) {
        DiaryResponseDto.detailResponse response = diaryService.getDiary(diaryId);
        return ApiResponse.onSuccess(response);
    }

    @Operation(summary = "특정 아이의 일기 목록 조회", description = "childId를 통해 일기 목록을 조회합니다.")
    @GetMapping("/child/{childId}")
    public ApiResponse<DiaryResponseDto.ListResponse> getDiaries(
            @PathVariable UUID childId,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        DiaryResponseDto.ListResponse response = diaryService.getDiaryListByChild(childId, pageable);
        return ApiResponse.onSuccess(response);
    }

    @Operation(summary = "최근 일기 목록 조회", description = "전체 일기 중 최근 10개의 일기를 조회합니다.")
    @GetMapping("/recent")
    public ApiResponse<List<DiaryResponseDto.detailResponse>> getRecentDiaries() {
        List<DiaryResponseDto.detailResponse> response = diaryService.getRecentDiaries();
        return ApiResponse.onSuccess(response);
    }*/

} 