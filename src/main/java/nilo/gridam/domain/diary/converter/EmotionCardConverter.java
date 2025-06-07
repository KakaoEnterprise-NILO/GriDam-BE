package nilo.gridam.domain.diary.converter;

import nilo.gridam.domain.diary.dto.DiaryResponseDto;
import nilo.gridam.domain.diary.dto.EmotionCardResponseDto;
import nilo.gridam.domain.diary.dto.HashtagDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.image.entity.ImageFile;
import nilo.gridam.domain.diary.entity.Hashtag;

import nilo.gridam.domain.diary.entity.EmotionStat;
import org.springframework.data.domain.Slice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmotionCardConverter {

    public static EmotionCard toEmotionCard(Diary diary, DiaryResponseDto.EmotionAnalysis emotionAnalysis, ImageFile originalImageFile, String cardImageURL) {
        return EmotionCard.builder()
                .diary(diary)
                .emotion(emotionAnalysis.getMainEmotion())
                .phrase(emotionAnalysis.getPhrase())
                .source(emotionAnalysis.getSource())
                .originalImage(originalImageFile)
                .cardImageUrl(cardImageURL)
                .build();
    }

    public static EmotionCardResponseDto.getEmotionCard toEmotionCardResponseDto(EmotionCard emotionCard, EmotionStat emotionStat) {
        return EmotionCardResponseDto.getEmotionCard.builder()
                .emotion(emotionStat.getEmotion())
                .hashtags(emotionCard.getHashtags().stream()
                    .map(Hashtag::getTagName)
                    .collect(Collectors.toList()))
                .url(emotionCard.getCardImageUrl())
                .build();
    }

    public static EmotionCardResponseDto.EmotionCardList toEmotionCardListDto(
            List<EmotionCardResponseDto.EmotionCardList.CardInfo> cardInfoList, Long nextCursor, boolean hasNext) {
        return EmotionCardResponseDto.EmotionCardList.builder()
                .cardInfoList(cardInfoList)
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();
    }

    public static List<EmotionCardResponseDto.EmotionCardList.CardInfo> toCardInfoListDto(Slice<EmotionCard> emotionCards) {
        return emotionCards.getContent().stream()
                .map(EmotionCardConverter::toCardInfo)
                .toList();
    }

    private static EmotionCardResponseDto.EmotionCardList.CardInfo toCardInfo(EmotionCard emotionCard) {
        return EmotionCardResponseDto.EmotionCardList.CardInfo.builder()
                .cardImageUrl(emotionCard.getCardImageUrl())
                .emotionCardId(emotionCard.getId())
                .emotion(emotionCard.getEmotion())
                .createdAt(emotionCard.getCreatedAt().toLocalDate())
                .build();
    }

    public static EmotionCardResponseDto.getEmotionCardImage toEmotionCardImageResponseDto(EmotionCard emotionCard) {
        return EmotionCardResponseDto.getEmotionCardImage.builder()
                .emotionCardId(emotionCard.getId())
                .imageUrl(emotionCard.getCardImageUrl())
                .build();
    }

    public static EmotionCardResponseDto.EmotionCardInfo toEmotionCardInfo(EmotionCard emotionCard) {
        return EmotionCardResponseDto.EmotionCardInfo.builder()
                .cardImageUrl(emotionCard.getCardImageUrl())
                .emotionCardId(emotionCard.getId())
                .emotion(emotionCard.getEmotion())
                .build();
    }

    public static EmotionCardResponseDto.EmotionCardInfo toEmotionCardImageInfo(EmotionCard emotionCard, List<Map<String, Double>> emotions, List<HashtagDto> hashtags) {
        return EmotionCardResponseDto.EmotionCardInfo.builder()
                .cardImageUrl(emotionCard.getCardImageUrl())
                .emotionCardId(emotionCard.getId())
                .emotion(emotionCard.getEmotion())
                .emotions(emotions)
                .hashtags(hashtags)
                .build();
    }
}
