package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.image.entity.Image;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

public class DiaryConverter {

    // Entity → DTO (상세 조회용)
    public static DiaryResponseDto.detailResponse toDto(Diary diary) {
        return DiaryResponseDto.detailResponse.builder()
                .id(diary.getId())
                .childId(diary.getChild().getUser().getId())
                .childName(diary.getChild().getName())
                .imageId(diary.getImage().getId())
                .content(diary.getContent())
                .createdAt(diary.getCreatedAt())
                .updatedAt(diary.getUpdatedAt())
                .build();
    }

    // DTO (DiaryRequest) → Entity 변환
    public static Diary toEntity(DiaryRequestDto.Write request, Child child, Image image) {
        return Diary.builder()
                .child(child)
                .image(image)
                .content(request.getContent())
                .build();
    }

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
    }
}

