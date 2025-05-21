package nilo.gridam.domain.notice.converter;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;
import nilo.gridam.domain.notice.service.NoticeFormatter;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.domain.Slice;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
public class NotificationConverter {

    private static final NoticeFormatter noticeFormatter = new NoticeFormatter();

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
        String message = noticeFormatter.format(notification);
        return NotificationResponseDto.NotiList.Noti.builder()
                .id(notification.getId())
                .noticeType(notification.getNoticeType())
                .entityId(notification.getEntityId())
                .imageUrl(notification.getImageUrl())
                .message(message)
                .content(notification.getContent())
                .checked(notification.isChecked())
                .createdAt(notification.getCreatedAt().toString())
                .build();
    }

    public static Notification toNotification(NoticeType noticeType, Long entityId, String actionDetail, String content, String imageUrl, User user, User actor) {
        return Notification.builder()
                .noticeType(noticeType)
                .entityId(entityId)
                .actionDetail(actionDetail)
                .content(content)
                .imageUrl(imageUrl)
                .user(user)
                .actor(actor)
                .checked(false) // 기본값: 읽지 않음
                .build();
    }
}
