package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.service.DiaryService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@RestController
@RequiredArgsConstructor
@RequestMapping("/diarys")
@Tag(name = "diary", description = "일기 API 입니다.")
public class DiaryController {

    private final DiaryService diaryService;

    @Operation(summary = "일기 등록", description = "childId, imageId, content 를 통해 일기를 등록합니다.")
    @PostMapping
    public ApiResponse<DiaryResponseDto.detailResponse> createDiary(@RequestBody DiaryRequestDto.Write request) {
        DiaryResponseDto.detailResponse response = diaryService.createDiary(request);
        return ApiResponse.onSuccess(response);
    }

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
    }

} 