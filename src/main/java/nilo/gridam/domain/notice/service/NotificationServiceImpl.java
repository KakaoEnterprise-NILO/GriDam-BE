package nilo.gridam.domain.notice.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.notice.converter.NotificationConverter;
import nilo.gridam.domain.notice.dto.NotificationResponseDto;
import nilo.gridam.domain.notice.entity.Notification;
import nilo.gridam.domain.notice.repository.NotificationRepository;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.FollowRepository;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final FollowRepository followRepository;

    @Override
    public NotificationResponseDto.NotiList getRecentNotifications(UUID userId, Long cursor, int size) {

        // 최근 알림 조회
        Slice<Notification> notifications = notificationRepository.findRecentNotificationsByUserId(userId, cursor, size);

        // 다음 커서 계산
        Long nextCursor = notifications.hasNext() ? notifications.getContent().get(notifications.getContent().size() - 1).getId() : null;

        // 알림 읽음 처리
        List<Notification> notificationList = notifications.getContent();
        notificationList.forEach(n -> n.setChecked(true));
        notificationRepository.saveAll(notificationList);

        // 최근 알림 DTO 변환
        return NotificationConverter.toNotiListDto(notificationList, nextCursor, notifications.hasNext());
    }

    @Override
    public NotificationResponseDto.NotiList getUncheckedNotifications(UUID userId, Long cursor, int size) {

        // 안 읽은 알림 조회
        Slice<Notification> notifications = notificationRepository.findUncheckNotificationsByUserId(userId, cursor, size);

        // 다음 커서 계산
        Long nextCursor = notifications.hasNext() ? notifications.getContent().get(notifications.getContent().size() - 1).getId() : null;

        // 알림 읽음 처리
        List<Notification> notificationList = notifications.getContent();
        notificationList.forEach(n -> n.setChecked(true));
        notificationRepository.saveAll(notificationList);

        // 안 읽은 알림 DTO 변환
        return NotificationConverter.toNotiListDto(notificationList, nextCursor, notifications.hasNext());
    }

    @Override
    public void createNotificationForUser(NoticeType noticeType, Long entityId, String actionDetail, String content, String imageUrl, UUID actorId, UUID userId) {

        // 1. 알림을 발생시킨 유저와 받을 유저가 같으면 알림 생성하지 않음
        if (actorId.equals(userId)) {
            return;
        }

        // 2. 알림을 받을 유저 조회
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 3. 알림을 발생 시킨 유저 조회
        User actor = userRepository.findById(actorId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 4. Notification 객체 생성 및 값 세팅
        Notification notification = NotificationConverter.toNotification(noticeType, entityId, actionDetail, content, imageUrl, user, actor);

        // 5. DB에 저장
        notificationRepository.save(notification);
    }

    @Override
    public void createNotificationForFollowers(NoticeType noticeType, Long entityId, String actionDetail, String content, String imageUrl, UUID actorId) {

        // 1. 알림을 발생시킨 유저 (나) 조회
        User actor = userRepository.findById(actorId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        // 2. 나를 팔로우한 모든 유저 목록 조회
        List<User> followers = followRepository.findFollowersByUserId(actorId);

        // 3. 팔로워 각각에게 알림 생성 및 저장
        for (User follower : followers) {
            Notification notification = NotificationConverter.toNotification(
                    noticeType, entityId, actionDetail, content, imageUrl, follower, actor);
            notificationRepository.save(notification);
        }
    }

}
