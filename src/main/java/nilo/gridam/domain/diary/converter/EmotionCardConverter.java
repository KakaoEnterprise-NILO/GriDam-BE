package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.Hashtag;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.user.entity.EmotionStat;

import java.util.stream.Collectors;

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
                .emotion(emotionStat.getEmotion())
                .hashtags(emotionCard.getHashtags().stream()
                    .map(Hashtag::getTagName)
                    .collect(Collectors.toList()))
                .url(emotionCard.getCardImage().getUrl())
                .build();
    }

    public static EmotionCardResponseDto.getEmotionCardImage toEmotionCardImageResponseDto(EmotionCard emotionCard) {
        return EmotionCardResponseDto.getEmotionCardImage.builder()
                .emotionCardId(emotionCard.getId())
                .imageUrl(emotionCard.getCardImage().getUrl())
                .build();
    }
}
