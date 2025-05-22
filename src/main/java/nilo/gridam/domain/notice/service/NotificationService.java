package nilo.gridam.domain.notice.service;

import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;

import java.util.UUID;

public interface NotificationService {

    NotificationResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size);

    NotificationResponseDto.NotiList getUncheckedNotifications(UUID userId, Long cursor, int size);

    Notification createNotification(NoticeType noticeType, Long entityId, String actionDetail, String message, String imageUrl, UUID userId, UUID targetId);
}
