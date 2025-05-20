package nilo.gridam.domain.notice.converter;

import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.domain.Slice;

import java.time.LocalDateTime;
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

    public static Notification toNotification(NoticeType noticeType, Long entityId, String actionDetail, String title, String message, String imageUrl, User user, User actor) {
        return Notification.builder()
                .noticeType(noticeType)
                .entityId(entityId)
                .actionDetail(actionDetail)
                .title(title)
                .message(message)
                .imageUrl(imageUrl)
                .user(user)
                .actor(actor)
                .checked(false) // 기본값: 읽지 않음
                .build();
    }
}
