package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.Image.entity.Image;
import nilo.gridam.domain.Image.repository.ImageRepository;
import nilo.gridam.domain.diary.converter.DiaryConverter;
import nilo.gridam.domain.diary.dto.DiaryRequest;
import nilo.gridam.domain.diary.dto.DiaryResponse;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.user.repository.ChildRepository;
import nilo.gridam.global.exception.RestApiException;
import nilo.gridam.global.exception.code.status.GlobalErrorStatus;
import nilo.gridam.domain.enums.EntityType;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DiaryService {

    private final DiaryRepository diaryRepository;
    private final ChildRepository childRepository;
    private final ImageRepository imageRepository;

    // 일기 생성
    @Transactional
    public DiaryResponse createDiary(DiaryRequest request) {
        // 아이 유효성 검사
        Child child = childRepository.findById(request.getChildId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.USER_NOT_FOUND));

        // 이미지 유효성 검사
        Image image = imageRepository.findById(request.getImageId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.PICTURE_NO_ATTACHED));

        // 일기 생성
        Diary diary = DiaryConverter.toEntity(request, child, image);

        // 일기 저장
        Diary savedDiary = diaryRepository.save(diary);

        // 이미지 Entity에 일기 Entity Type과 ID 저장
        image.assignToEntity(savedDiary.getId().toString(), EntityType.DIARY);
        imageRepository.save(image);

        return DiaryConverter.toDto(savedDiary);
    }

    // 일기 삭제
    @Transactional
    public void deleteDiary(UUID diaryId) {
        // ***************************************************************//
        // 아이 유효성 검사 (JWT가 구현이 되면 추가할 예정)
        // ***************************************************************//

        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._NOT_FOUND));

        diaryRepository.delete(diary);
    }

    // 일기 수정
    @Transactional
    public DiaryResponse updateDiary(UUID diaryId, DiaryRequest request) {
        // ***************************************************************//
        // 아이 유효성 검사 (JWT가 구현이 되면 추가할 예정)
        // ***************************************************************//

        // 일기 유효성 검사
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._NOT_FOUND));

        // 이미지 유효성 검사
        Image image = imageRepository.findById(request.getImageId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.PICTURE_NO_ATTACHED));

        // Diary 필드 수정
        diary.updateDiary(request.getContent(), image);

        // 저장
        Diary updatedDiary = diaryRepository.save(diary);

        // 이미지 Entity 업데이트
        image.assignToEntity(updatedDiary.getId().toString(), EntityType.DIARY);
        imageRepository.save(image);

        return DiaryConverter.toDto(updatedDiary);
    }

    // 일기 상세 조회
    public DiaryResponse getDiary(UUID diaryId) {
        // 일기 유효성 검사
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._NOT_FOUND));

        return DiaryConverter.toDto(diary);
    }

    // 아이의 일기 목록 조회
    public DiaryResponse.ListResponse getDiaryListByChild(UUID childId, Pageable pageable) {
        // 아이 유효성 검사
        if (!childRepository.existsById(childId)) {
            throw new RestApiException(GlobalErrorStatus.USER_NOT_FOUND);
        }

        // 일기 목록 조회
        Page<Diary> diaryPage = diaryRepository.findByChildUserId(childId, pageable);

        return DiaryConverter.toListResponse(diaryPage);
    }

    // 최근 생성된 10개의 일기 목록 조회
    public List<DiaryResponse> getRecentDiaries() {
        // 일기 목록 조회
        List<Diary> diaries = diaryRepository.findTop10OrderByCreatedAtDesc();

        return DiaryConverter.toDtoList(diaries);
    }
}