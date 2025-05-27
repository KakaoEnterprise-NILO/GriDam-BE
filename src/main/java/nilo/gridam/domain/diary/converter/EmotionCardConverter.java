package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.user.entity.EmotionStat;

public class EmotionCardConverter {

    public static EmotionCard toEmotionCard(Diary diary, DiaryResponseDto.EmotionAnalysis emotionAnalysis) {
        return EmotionCard.builder()
                .diary(diary)
                .emotion(emotionAnalysis.getMainEmotion())
                .phrase(emotionAnalysis.getPhrase())
                .source(emotionAnalysis.getSource())
                .build();
    }

    public static EmotionCardResponseDto.getEmotionCard toEmotionCardResponseDto(EmotionCard emotionCard, EmotionStat emotionStat) {
        return EmotionCardResponseDto.getEmotionCard.builder()
                .date(emotionStat.getDate().toString())
                .day(emotionStat.getDay())
                .emotion(emotionStat.getEmotion())
                .hashtags(emotionCard.getHashtags())
                .cardImage(emotionCard.getCardImage())
                .build();
    }

    public static EmotionCardResponseDto.getEmotionCard toEmotionCardResponseDto(EmotionCard emotionCard, EmotionStat emotionStat) {
        return EmotionCardResponseDto.getEmotionCard.builder()
                .date(emotionStat.getDate().toString())
                .day(emotionStat.getDay())
                .emotion(emotionStat.getEmotion())
                .hashtags(emotionCard.getHashtags())
                .cardImage(emotionCard.getCardImage())
                .build();
    }
}

