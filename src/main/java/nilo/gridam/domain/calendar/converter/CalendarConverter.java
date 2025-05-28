package nilo.gridam.domain.calendar.converter;

import nilo.gridam.domain.calendar.dto.CalendarResponseDto;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.entity.EmotionCard;

import java.util.List;

public class CalendarConverter {

    public static CalendarResponseDto.GetCalendarDay toGetCalendarDay(Diary diary, EmotionCard emotionCard) {
        return CalendarResponseDto.GetCalendarDay.builder()
                .diaryId(diary.getId())
                .day(diary.getCreatedAt().getDayOfMonth())
                .emotion(emotionCard.getEmotion())
                .title(diary.getTitle())
                .hashtags(emotionCard.getHashtags().stream().map(hashtag -> hashtag.getTagName()).toList())
                .build();
    }

    public static CalendarResponseDto.GetCalendarList toGetCalendarList(int year, int month, List<CalendarResponseDto.GetCalendarDay> calendarDays) {
        return CalendarResponseDto.GetCalendarList.builder()
                .year(year)
                .month(month)
                .calendarDayList(calendarDays)
                .build();
    }
}
