package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Notification;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface NotificationCustomRepository {

    Slice<Notification> findRecentNotificationsByUserId(UUID userId, Long cursor, int size);
}