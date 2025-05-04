package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;

public class EmotionCardConverter {

    public static EmotionCard toEmotionCard(Diary diary, DiaryResponseDto.EmotionAnalysis emotionAnalysis) {
        return EmotionCard.builder()
                .diary(diary)
                .emotion(emotionAnalysis.getEmotion())
                .keyword(emotionAnalysis.getKeyword())
                .phrase(emotionAnalysis.getPhrase())
                .build();
    }
}

