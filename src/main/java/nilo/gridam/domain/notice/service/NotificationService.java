package nilo.gridam.domain.notice.service;

import nilo.gridam.domain.notice.dto.NotificationResponseDto;

import java.util.UUID;

public interface NotificationService {

    NotificationResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size);

    NotificationResponseDto.NotiList getUncheckedNotifications(UUID userId, Long cursor, int size);
}
