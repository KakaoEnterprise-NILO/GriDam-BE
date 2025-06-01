package nilo.gridam.domain.diary.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.diary.entity.QEmotionCard;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Repository
public class EmotionCardCustomRepositoryImpl implements EmotionCardCustomRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public Slice<EmotionCard> findEmotionCardsByUserId(UUID userId, Long cursor, int size, boolean isMyCard) {
        QEmotionCard emotionCard = QEmotionCard.emotionCard;

        List<EmotionCard> content = queryFactory
                .selectFrom(emotionCard)
                .where( // 조건절
                        emotionCard.diary.user.id.eq(userId),
                        isMyCard ? null : emotionCard.feed.isPublic.isTrue(),
                        cursorCondition(cursor)
                )
                .orderBy(emotionCard.id.desc()) // 내림차순 정렬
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
        return cursor != null ? QEmotionCard.emotionCard.id.lt(cursor) : null;
    }
}
