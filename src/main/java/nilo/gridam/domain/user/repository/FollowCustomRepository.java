package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Follow;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface FollowCustomRepository {
    Slice<Follow> findFollowsByUserId(UUID userId, Long cursor, int size);
}