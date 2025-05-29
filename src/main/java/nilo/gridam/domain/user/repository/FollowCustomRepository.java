package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.enums.FollowType;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.User;
import org.springframework.data.domain.Slice;

import java.util.List;
import java.util.UUID;

public interface FollowCustomRepository {
    Slice<Follow> findFollowsByUserIdAndFollowType(UUID userId, FollowType type, Long cursor, int size);

    List<User> findFollowersByUserId(UUID userId);
}