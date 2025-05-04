package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.user.entity.User;

public class DiaryConverter {

    // Entity → DTO 변환
    public static DiaryResponseDto.CreateDiary toCreateDiaryDto(Diary diary, DiaryResponseDto.EmotionAnalysis response) {
        return DiaryResponseDto.CreateDiary.builder()
                .id(diary.getId())
                .imageId(diary.getImage().getId())
                .title(diary.getTitle())
                .content(diary.getContent())
                .summary(response.getSummary())
                .emotion(response.getEmotion())
                .keyword(response.getKeyword())
                .phrase(response.getPhrase())
                .createdAt(diary.getCreatedAt())
                .updatedAt(diary.getUpdatedAt())
                .build();
    }

    // DTO (CreateDiary) → Entity 변환
    public static Diary toDiary(DiaryRequestDto.CreateDiary request, User user, Image image) {
        return Diary.builder()
                .user(user)
                .image(image)
                .title(request.getTitle())
                .content(request.getContent())
                .build();
    }
/*
    // List<Entity> → List<detailResponse> 변환
    public static List<DiaryResponseDto.detailResponse> toDtoList(List<Diary> diaries) {
        return diaries.stream()
                .map(DiaryConverter::toDto)
                .collect(Collectors.toList());
    }

    // Page<Entity> → ListResponse 변환
    public static DiaryResponseDto.ListResponse toListResponse(Page<Diary> diaryPage) {
        List<DiaryResponseDto.detailResponse> diaries = diaryPage.getContent().stream()
                .map(DiaryConverter::toDto)
                .collect(Collectors.toList());

        return DiaryResponseDto.ListResponse.builder()
                .diaries(diaries)
                .totalPages(diaryPage.getTotalPages())
                .totalElements(diaryPage.getTotalElements())
                .currentPage(diaryPage.getNumber())
                .size(diaryPage.getSize())
                .build();
    }*/
}

