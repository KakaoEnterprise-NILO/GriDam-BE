package nilo.gridam.domain.user.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.QFollow;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Repository
public class FollowCustomRepositoryImpl implements FollowCustomRepository{

    private final JPAQueryFactory queryFactory;

    @Override
    public Slice<Follow> findFollowsByUserId(UUID userId, Long cursor, int size) {
        QFollow follow = QFollow.follow;

        List<Follow> content = queryFactory
                .selectFrom(follow)
                .where( // 조건절
                        follow.user.id.eq(userId),
                        cursorCondition(cursor)
                )
                .orderBy(follow.id.desc()) // 내림차순 정렬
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
        return cursor != null ? QFollow.follow.id.lt(cursor) : null;
    }
}
