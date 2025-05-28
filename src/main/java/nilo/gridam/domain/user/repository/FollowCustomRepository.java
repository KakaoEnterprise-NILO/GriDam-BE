package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.enums.FollowType;
import nilo.gridam.domain.user.entity.Follow;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface FollowCustomRepository {
    Slice<Follow> findFollowsByUserIdAndFollowType(UUID userId, FollowType type, Long cursor, int size);
}