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
    public ApiResponse<DiaryResponseDto.CreateDiary> createDiary(
            @RequestPart(value = "image", required = false) MultipartFile image,
            @RequestPart @Valid DiaryRequestDto.CreateDiary request) throws IOException {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(diaryService.createDiary(request, userId, image));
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
}