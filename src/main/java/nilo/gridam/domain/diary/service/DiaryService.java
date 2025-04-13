package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.repository.ImageRepository;
import nilo.gridam.domain.diary.converter.DiaryConverter;
import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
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
    public DiaryResponseDto.detailResponse createDiary(DiaryRequestDto.Write request) {
        Child child = childRepository.findById(request.getChildId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.USER_NOT_FOUND));

        Image image = imageRepository.findById(request.getImageId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.PICTURE_NO_ATTACHED));

        Diary diary = DiaryConverter.toEntity(request, child, image);
        Diary savedDiary = diaryRepository.save(diary);

        image.assignToEntity(savedDiary.getId().toString(), EntityType.DIARY);
        imageRepository.save(image);

        return DiaryConverter.toDto(savedDiary);
    }

    // 일기 삭제
    @Transactional
    public void deleteDiary(UUID diaryId) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._NOT_FOUND));
        diaryRepository.delete(diary);
    }

    // 일기 수정
    @Transactional
    public DiaryResponseDto.detailResponse updateDiary(UUID diaryId, DiaryRequestDto.Write request) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._NOT_FOUND));

        Image image = imageRepository.findById(request.getImageId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.PICTURE_NO_ATTACHED));

        diary.updateDiary(request.getContent(), image);
        Diary updatedDiary = diaryRepository.save(diary);

        image.assignToEntity(updatedDiary.getId().toString(), EntityType.DIARY);
        imageRepository.save(image);

        return DiaryConverter.toDto(updatedDiary);
    }

    // 일기 상세 조회
    public DiaryResponseDto.detailResponse getDiary(UUID diaryId) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus._NOT_FOUND));

        return DiaryConverter.toDto(diary);
    }

    // 아이의 일기 목록 조회
    public DiaryResponseDto.ListResponse getDiaryListByChild(UUID childId, Pageable pageable) {
        if (!childRepository.existsById(childId)) {
            throw new RestApiException(GlobalErrorStatus.USER_NOT_FOUND);
        }

        Page<Diary> diaryPage = diaryRepository.findByChildUserId(childId, pageable);
        return DiaryConverter.toListResponse(diaryPage);
    }

    // 최근 생성된 10개의 일기 목록 조회
    public List<DiaryResponseDto.detailResponse> getRecentDiaries() {
        List<Diary> diaries = diaryRepository.findTop10OrderByCreatedAtDesc();
        return DiaryConverter.toDtoList(diaries);
    }
}
