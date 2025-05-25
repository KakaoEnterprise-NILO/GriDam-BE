package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.diary.entity.Hashtag;

public class HashtagConverter {

    public static Hashtag toHashtag(EmotionCard emotionCard, String tagName) {
        return Hashtag.builder()
                .emotionCard(emotionCard)
                .tagName(tagName)
                .build();
    }
}

