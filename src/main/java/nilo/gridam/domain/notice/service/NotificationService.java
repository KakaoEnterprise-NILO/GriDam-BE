package nilo.gridam.domain.notice.service;

import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;

import java.util.UUID;

public interface NotificationService {

    NotificationResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size);

    NotificationResponseDto.NotiList getUncheckedNotifications(UUID userId, Long cursor, int size);

    void createNotificationForUser(NoticeType noticeType, Long entityId, String actionDetail, String content, String imageUrl, UUID actorId, UUID userId);

    void createNotificationForFollowers(NoticeType noticeType, Long entityId, String actionDetail, String content, String imageUrl, UUID actorId);
}
