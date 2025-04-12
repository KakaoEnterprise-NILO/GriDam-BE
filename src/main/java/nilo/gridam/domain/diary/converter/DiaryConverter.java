package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponse;
import nilo.gridam.domain.diary.dto.DiaryRequest;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.Image.entity.Image;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

public class DiaryConverter {

    // Entity → DTO 변환
    public static DiaryResponse toDto(Diary diary) {
        return DiaryResponse.builder()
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
    // Service 단에서 미리 Child와 Image 엔티티를 조회한 후 전달받아서 변환
    public static Diary toEntity(DiaryRequest request, Child child, Image image) {
        return Diary.builder()
                .child(child)
                .image(image)
                .content(request.getContent())
                .build();
    }

    // List<Entity> → List<DTO> 변환 (pageable을 사용하지 않는 경우)
    public static List<DiaryResponse> toDtoList(List<Diary> diaries) {
        return diaries.stream()
                .map(DiaryConverter::toDto)
                .collect(Collectors.toList());
    }

    // Page<Entity> → List<DTO> 변환
    public static DiaryResponse.ListResponse toListResponse(Page<Diary> diaryPage) {
        List<DiaryResponse> diaries = diaryPage.getContent().stream()
                .map(DiaryConverter::toDto)
                .collect(Collectors.toList());

        return DiaryResponse.ListResponse.builder()
                .diaries(diaries)
                .totalPages(diaryPage.getTotalPages())
                .totalElements(diaryPage.getTotalElements())
                .currentPage(diaryPage.getNumber())
                .size(diaryPage.getSize())
                .build();
    }
}
