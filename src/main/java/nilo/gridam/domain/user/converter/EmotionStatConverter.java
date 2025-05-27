package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.user.dto.EmotionStatRequestDto;
import nilo.gridam.domain.user.dto.EmotionStatResponseDTO;
import nilo.gridam.domain.user.entity.EmotionStat;

import java.time.LocalDateTime;
import java.util.UUID;

public class EmotionStatConverter {
    public static EmotionStatResponseDTO.Period toPeriodDto(EmotionStat emotionStat) {
        return EmotionStatResponseDTO.Period.builder()
                .date(emotionStat.getDate())
                .emotion(emotionStat.getEmotion())
                .build();
    }

    public static EmotionStat toEntity(UUID uuid,EmotionStatRequestDto dto) {
        return EmotionStat.builder()
                .userId(uuid)
                .date(dto.getDate())
                .day(dto.getDay())
                .emotion(dto.getEmotion())
                .hashtag(dto.getHashtag())
                .build();
    }

    public static EmotionStatRequestDto toEmotionStatRequestDto(DiaryResponseDto.EmotionAnalysis emotionAnalysis, LocalDateTime dateTime) {
        return EmotionStatRequestDto.builder()
                .date(dateTime.toLocalDate())
                .day(dateTime.getDayOfWeek().name())
                .emotion(emotionAnalysis.getEmotions())
                .hashtag(emotionAnalysis.getHashtags())
                .build();
    }

}
