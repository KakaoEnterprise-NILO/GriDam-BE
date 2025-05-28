package nilo.gridam.domain.calendar.service;

import nilo.gridam.domain.calendar.dto.CalendarResponseDto;

import java.util.List;

public interface CalendarService {
    public List<CalendarResponseDto.GetCalendarDay> getMonthlyDiaryList(int year, int month);
}
