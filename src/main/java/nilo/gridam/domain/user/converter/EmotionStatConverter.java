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

    public static EmotionStat toEntity(UUID userId, EmotionStatRequestDto dto) {
        EmotionStat entity = new EmotionStat();
        entity.setUserId(userId);
        entity.setDate(dto.getDate());
        entity.setDay(dto.getDay());
        entity.setEmotion(dto.getEmotion());
        entity.setHashtag(dto.getHashtag());
        return entity;
    }

}
