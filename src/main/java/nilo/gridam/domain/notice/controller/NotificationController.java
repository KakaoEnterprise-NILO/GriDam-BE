package nilo.gridam.domain.notice.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.service.NotificationService;
import nilo.gridam.global.auth.util.SecurityUtil;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final SecurityUtil securityUtil;
    private final NotificationService notificationService;

    @GetMapping("/notifications/recent")
    @Operation(summary = "최근 알림 조회 API", description = "사용자의 최근 알림을 조회하는 API 입니다.")
    public ApiResponse<NotificationResponseDto.NotiList> getRecentNotifications(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "3") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(notificationService.getRecentNotifications(userId, cursor, size));
    }

    @GetMapping("/notifications/unchecked")
    @Operation(summary = "안읽은 알림 조회 API", description = "사용자의 안읽은 알림을 조회하는 API 입니다.")
    public ApiResponse<NotificationResponseDto.NotiList> getUncheckedNotifications(
            @RequestParam(required = false) @Min(value = 0, message = "cursor는 0 이상 입니다.") Long cursor,
            @RequestParam(defaultValue = "4") @Min(value = 1, message = "pageSize는 0보다 커야 합니다.") int size
    ) {
        UUID userId = securityUtil.getCurrentUserId();
        return ApiResponse.onSuccess(notificationService.getUncheckedNotifications(userId, cursor, size));
    }
}
