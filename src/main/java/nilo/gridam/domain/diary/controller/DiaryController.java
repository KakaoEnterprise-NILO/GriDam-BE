package nilo.gridam.domain.diary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.dto.DiaryRequest;
import nilo.gridam.domain.diary.dto.DiaryResponse;
import nilo.gridam.domain.diary.service.DiaryService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<DiaryResponse> createDiary(@RequestBody DiaryRequest request) {
        DiaryResponse response = diaryService.createDiary(request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "일기 삭제", description = "diaryId 를 통해 일기를 삭제합니다.")
    @DeleteMapping("/{diaryId}")
    public ResponseEntity<Void> deleteDiary(@PathVariable UUID diaryId) {
        diaryService.deleteDiary(diaryId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "일기 수정", description = "JWT를 통해 userId를 확인하고, diaryId를 통해 일기를 수정합니다.")
    @Tag(name = "diary", description = "일기 수정")
    @PatchMapping("/{diaryId}")
    public ResponseEntity<DiaryResponse> updateDiary(
            @PathVariable UUID diaryId,
            @RequestBody DiaryRequest request) {
        DiaryResponse response = diaryService.updateDiary(diaryId, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "일기 상세 조회", description = "diaryId를 통해 일기를 조회합니다.")
    @GetMapping("/{diaryId}")
    public ResponseEntity<DiaryResponse> getDiary(@PathVariable UUID diaryId) {
        DiaryResponse response = diaryService.getDiary(diaryId);
        return ResponseEntity.ok(response);
    }
    @Operation(summary = "일기 목록 조회", description = "childId를 통해 일기 목록을 조회합니다.")
    @Tag(name = "diary", description = "일기 목록 조회")
    @GetMapping("/{childId}")
    public ResponseEntity<DiaryResponse.ListResponse> getDiaries(
            @PathVariable UUID childId,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        DiaryResponse.ListResponse response = diaryService.getDiaryListByChild(childId, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "최근 10개의 일기 목록 조회", description = "createdAt 을 바탕으로 정렬된 최근 10개의 일기를 조회합니다.")
    @GetMapping("/recent")
    public ResponseEntity<List<DiaryResponse>> getRecentDiaries() {
        List<DiaryResponse> response = diaryService.getRecentDiaries();
        return ResponseEntity.ok(response);
    }

} 