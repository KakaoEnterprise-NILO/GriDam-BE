package nilo.gridam.domain.notice.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.notice.converter.NotificationConverter;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;
import nilo.gridam.domain.notice.repository.NotificationRepository;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    public NotificationResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size) {

        // 최근 알림 조회
        Slice<Notification> notifications = notificationRepository.findRecentNotificationsByUserId(userId, cursor, size);

        // 다음 커서 계산
        Long nextCursor = notifications.hasNext() ? notifications.getContent().get(notifications.getContent().size() - 1).getId() : null;

        // 최근 알림 DTO 변환
        return NotificationConverter.toNotiListDto(notifications, nextCursor, notifications.hasNext());
    }

    @Override
    public NotificationResponseDto.NotiList getUncheckedNotifications(UUID userId, Long cursor, int size) {

        // 안 읽은 알림 조회
        Slice<Notification> notifications = notificationRepository.findUncheckNotificationsByUserId(userId, cursor, size);

        // 다음 커서 계산
        Long nextCursor = notifications.hasNext() ? notifications.getContent().get(notifications.getContent().size() - 1).getId() : null;

        // 안 읽은 알림 DTO 변환
        return NotificationConverter.toNotiListDto(notifications, nextCursor, notifications.hasNext());
    }
}
