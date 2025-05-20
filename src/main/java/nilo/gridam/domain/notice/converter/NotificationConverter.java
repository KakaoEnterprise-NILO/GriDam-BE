package nilo.gridam.domain.notice.converter;

import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;
import org.springframework.data.domain.Slice;

import java.util.List;

public class NotificationConverter {

    public static NotificationResponseDto.NotiList toNotiListDto(Slice<Notification> notifications, Long nextCursor, boolean hasNext) {
        return NotificationResponseDto.NotiList.builder()
                .notiList(toNotiList(notifications))
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .build();
    }

    private static List<NotificationResponseDto.NotiList.Noti> toNotiList(Slice<Notification> notifications) {
        return notifications.getContent().stream()
                .map(NotificationConverter::toNotiDto)
                .toList();
    }

    private static NotificationResponseDto.NotiList.Noti toNotiDto(Notification notification) {
        return NotificationResponseDto.NotiList.Noti.builder()
                .id(notification.getId())
                .noticeType(notification.getNoticeType())
                .entityId(notification.getEntityId())
                .message(notification.getMessage())
                .checked(notification.isChecked())
                .createdAt(notification.getCreatedAt().toString())
                .build();
    }
}
