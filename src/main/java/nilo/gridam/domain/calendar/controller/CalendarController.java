package nilo.gridam.domain.calendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.calendar.converter.CalendarConverter;
import nilo.gridam.domain.calendar.dto.CalendarResponseDto;
import nilo.gridam.domain.calendar.service.CalendarService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/calendar")
@Tag(name = "calendar", description = "캘린더 API 입니다.")

public class CalendarController {
    private final CalendarService calendarService;

    @GetMapping
    @Operation(summary = "월별 일기 조회 API", description = "지정한 연도와 월에 해당하는 일기 목록을 조회합니다.")
    public ApiResponse<CalendarResponseDto.GetCalendarList> getMonthlyDiaryList(
            @RequestParam int year,
            @RequestParam int month
    ) {
        List<CalendarResponseDto.GetCalendarDay> calendarDays = calendarService.getMonthlyDiaryList(year, month);
        return ApiResponse.onSuccess(CalendarConverter.toGetCalendarList(year, month, calendarDays));
    }
}
