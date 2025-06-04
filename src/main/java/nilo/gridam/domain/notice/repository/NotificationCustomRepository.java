package nilo.gridam.domain.notice.repository;

import nilo.gridam.domain.notice.entity.Notification;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface NotificationCustomRepository {

    Slice<Notification> findRecentNotificationsByUserId(UUID userId, Long cursor, int size);

    Slice<Notification> findUncheckNotificationsByUserId(UUID userId, Long cursor, int size);
}