package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.user.entity.User;
import java.util.stream.Collectors;
import java.util.Collections;

public class DiaryConverter {

    // Entity → DTO 변환
    public static DiaryResponseDto.CreateDiary toCreateDiaryDto(Diary diary, DiaryResponseDto.EmotionAnalysis response) {
        return DiaryResponseDto.CreateDiary.builder()
                .id(diary.getId())
                .imageUrl(diary.getImageUrl())
                .title(diary.getTitle())
                .content(diary.getContent())
                .summary(response.getSummary())
                .emotion(response.getMainEmotion())
                .phrase(response.getPhrase())
                .source(response.getSource())
                .hashtags(response.getHashtags())
                .createdAt(diary.getCreatedAt())
                .updatedAt(diary.getUpdatedAt())
                .build();
    }

    // DTO (CreateDiary) → Entity 변환
    public static Diary toDiary(DiaryRequestDto.CreateDiary request, User user) {
        return Diary.builder()
                .user(user)
                .title(request.getTitle())
                .content(request.getContent())
                .build();
    }

    public static DiaryResponseDto.GetDiary toGetDiaryDto(Diary diary) {
        return DiaryResponseDto.GetDiary.builder()
                .title(diary.getTitle())
                .content(diary.getContent())
                .imageUrl(diary.getImageUrl())
                .build();
    }


    public static DiaryRequestDto.OverlayRequest toDiaryOverlayRequestDTO(String imageURL, DiaryResponseDto.EmotionAnalysis emotionAnalysis) {
        return DiaryRequestDto.OverlayRequest.builder()
                .imageUrl(imageURL)
                .phrase(emotionAnalysis.getPhrase())
                .source(emotionAnalysis.getSource())
                .build();
    }

    // Entity → DTO 변환 (CreateDiary)
    public static DiaryRequestDto.CreateDiary toCreateDiaryRequestDto(Diary diary) {
        return DiaryRequestDto.CreateDiary.builder()
                .title(diary.getTitle())
                .content(diary.getContent())
                .build();
    }

    public static DiaryResponseDto.WriteDiary toWriteDiaryDto(Diary diary) {
        return DiaryResponseDto.WriteDiary.builder()
                .title(diary.getTitle())
                .imageUrl(diary.getImageUrl())
                .content(diary.getContent())
                .diaryId(diary.getId())
                .build();
    }
    public static DiaryResponseDto.GetDiaryListItem toGetDiaryListItemDto(Diary diary) {
        return DiaryResponseDto.GetDiaryListItem.builder()
                .diaryId(diary.getId())
                .title(diary.getTitle())
                .content(diary.getContent())
                .date(diary.getCreatedAt().toLocalDate())
                .imageUrl(diary.getImageUrl())
                .hashtags(
                    diary.getEmotionCard() != null
                        ? diary.getEmotionCard().getHashtags().stream()
                            .map(h -> h.getTagName())
                            .collect(Collectors.toList())
                        : Collections.emptyList()
                )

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
