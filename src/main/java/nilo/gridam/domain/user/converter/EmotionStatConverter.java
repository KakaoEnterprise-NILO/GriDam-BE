package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.user.dto.EmotionStatRequestDto;
import nilo.gridam.domain.user.dto.EmotionStatResponseDTO;
import nilo.gridam.domain.user.entity.EmotionStat;

import java.util.List;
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

}
