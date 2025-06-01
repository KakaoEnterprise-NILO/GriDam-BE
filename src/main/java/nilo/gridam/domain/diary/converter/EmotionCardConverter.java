package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryRequestDto;
import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.Hashtag;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.image.entity.ImageFile;
import nilo.gridam.domain.user.entity.EmotionStat;

import java.util.stream.Collectors;

public class EmotionCardConverter {

    public static EmotionCard toEmotionCard(Diary diary, DiaryResponseDto.EmotionAnalysis emotionAnalysis, ImageFile originalImageFile, String cardImageURL) {
        return EmotionCard.builder()
                .diary(diary)
                .emotion(emotionAnalysis.getMainEmotion())
                .phrase(emotionAnalysis.getPhrase())
                .source(emotionAnalysis.getSource())
                .originalImage(originalImageFile)
                .cardImage(cardImageURL)
                .build();
    }

    public static EmotionCardResponseDto.getEmotionCard toEmotionCardResponseDto(EmotionCard emotionCard, EmotionStat emotionStat) {
        return EmotionCardResponseDto.getEmotionCard.builder()
                .emotion(emotionStat.getEmotion())
                .hashtags(emotionCard.getHashtags().stream()
                    .map(Hashtag::getTagName)
                    .collect(Collectors.toList()))
                .url(emotionCard.getCardImage())
                .build();
    }

}

