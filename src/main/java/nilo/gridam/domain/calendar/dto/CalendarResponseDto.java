package nilo.gridam.domain.calendar.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import nilo.gridam.domain.community.dto.CommentResponseDto;
import nilo.gridam.domain.diary.entity.Hashtag;
import nilo.gridam.domain.enums.Emotion;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CalendarResponseDto {
    @Schema(description = "특정 날짜 캘린더 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetCalendarDay {
        private UUID diaryId;
        private int day;
        private Emotion emotion;
        private String title;
        private List<Hashtag> hashtags;
    }

    @Schema(description = "특정 월 캘린더 DTO")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetCalendarList {
        private int year;
        private int month;
        List<CalendarResponseDto.GetCalendarDay> calendarDayList;
    }
}
