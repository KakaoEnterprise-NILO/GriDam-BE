package nilo.gridam.domain.notice.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.notice.entity.Notification;
import nilo.gridam.domain.notice.entity.QNotification;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Repository
public class NotificationCustomRepositoryImpl implements NotificationCustomRepository{

    private final JPAQueryFactory queryFactory;

    QNotification notification = QNotification.notification;

    @Override
    public Slice<Notification> findRecentNotificationsByUserId(UUID userId, Long cursor, int size) {
        List<Notification> content = queryFactory
                .selectFrom(notification)
                .where( // 조건절
                        notification.user.id.eq(userId),
                        cursorCondition(cursor)
                )
                .orderBy(notification.id.desc()) // 내림차순 정렬
                .limit(size + 1) // 다음 페이지 존재 여부 확인을 위해 1개 더 가져옴
                .fetch();

        boolean hasNext = content.size() > size;
        if (hasNext) {
            content.remove(content.size() - 1); // 마지막 요소 제거
        }

        return new SliceImpl<>(content, PageRequest.of(0, size), hasNext);
    }

    @Override
    public Slice<Notification> findUncheckNotificationsByUserId(UUID userId, Long cursor, int size) {
        List<Notification> content = queryFactory
                .selectFrom(notification)
                .where( // 조건절
                        notification.user.id.eq(userId),
                        notification.checked.isFalse(),
                        cursorCondition(cursor)
                )
                .orderBy(notification.id.desc()) // 내림차순 정렬
                .limit(size + 1) // 다음 페이지 존재 여부 확인을 위해 1개 더 가져옴
                .fetch();

        boolean hasNext = content.size() > size;
        if (hasNext) {
            content.remove(content.size() - 1); // 마지막 요소 제거
        }

        return new SliceImpl<>(content, PageRequest.of(0, size), hasNext);
    }

    private BooleanExpression cursorCondition(Long cursor) {
        // 커서가 null이 아닐 경우에만 조건 추가
        // cursor보다 더 작은 값의 경우에만 조회
        return cursor != null ? notification.id.lt(cursor) : null;
    }
}
