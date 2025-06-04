package nilo.gridam.domain.calendar.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.calendar.converter.CalendarConverter;
import nilo.gridam.domain.calendar.dto.CalendarResponseDto;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CalendarServiceImpl implements CalendarService {
    private final DiaryRepository diaryRepository;

    @Override
    public List<CalendarResponseDto.GetCalendarDay> getMonthlyDiaryList(int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        // LocalDateTime으로 변환하여 정확한 범위 검색
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        // 데이터베이스 레벨에서 필터링하고 연관 엔티티를 함께 가져오기
        return diaryRepository.findMonthlyDiariesWithEmotionCard(startDateTime, endDateTime)
                .stream()
                .map(diary -> CalendarConverter.toGetCalendarDay(diary, diary.getEmotionCard()))
                .toList();
    }
}