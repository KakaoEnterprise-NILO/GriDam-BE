package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.diary.dto.EmotionStatRequestDto;
import nilo.gridam.domain.diary.dto.EmotionStatResponseDto;
import nilo.gridam.domain.diary.entity.EmotionStat;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class EmotionStatConverter {
    public static EmotionStatResponseDto.Period toPeriodDto(EmotionStat emotionStat) {
        return EmotionStatResponseDto.Period.builder()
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
                .keyword(dto.getKeyword())
                .build();
    }

    /*
    public static EmotionStatRequestDto toEmotionStatRequestDto(DiaryResponseDto.EmotionAnalysis emotionAnalysis, LocalDateTime dateTime) {
        return EmotionStatRequestDto.builder()
                .date(dateTime.toLocalDate())
                .day(dateTime.getDayOfWeek().name())
                .emotion(emotionAnalysis.getEmotions())
                .hashtag(emotionAnalysis.getHashtags())
                .keyword(emotionAnalysis.getKeyword())
                .build();
    }
    */

    public static EmotionStatRequestDto toEmotionStatRequestDto(DiaryResponseDto.EmotionAnalysis emotionAnalysis, LocalDateTime dateTime) {
        // UTC 기준으로 들어온 시간을 KST(+9시간)으로 변환
        LocalDateTime adjustedDateTime = dateTime.plusHours(9);

        return EmotionStatRequestDto.builder()
                .date(adjustedDateTime.toLocalDate())
                .day(adjustedDateTime.getDayOfWeek().name())
                .emotion(emotionAnalysis.getEmotions())
                .hashtag(emotionAnalysis.getHashtags())
                .keyword(emotionAnalysis.getKeyword())
                .build();
    }

    public static EmotionStatResponseDto.GetEmotionStatsByMonth toGetEmotionStatByMonthDto(List<EmotionStat> stats, Map<Emotion, Integer> emotionRatio) {
        return EmotionStatResponseDto.GetEmotionStatsByMonth.builder()
                .totalCount(stats.size())
                .ratios(emotionRatio)
                .build();
    }
}
