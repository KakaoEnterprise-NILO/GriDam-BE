package nilo.gridam.domain.notice.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.converter.NotificationConverter;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;
import nilo.gridam.domain.notice.repository.NotificationRepository;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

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

    @Override
    public Notification createNotification(NoticeType noticeType, Long entityId, String actionDetail, String message, String imageUrl, UUID userId, UUID targetId) {
        // 1. 알림을 받을 유저 조회
        User user = userRepository.findById(targetId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 2. 알림을 발생 시킨 유저 조회
        User actor = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        String title = null; // TODO : 제목을 어떻게 넘겨줄 지 고민, 필요 값만 넘기고 프론트에서 메시지 조합 or 백에서 조합해서 전달

        // 3. Notification 객체 생성 및 값 세팅
        Notification notification = NotificationConverter.toNotification(noticeType, entityId, actionDetail, title, message, imageUrl, user, actor);

        // 4. DB에 저장
        notificationRepository.save(notification);

        // 5. 저장된 객체 반환
        return notification;
    }

}
