package nilo.gridam.domain.user.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.code.UserErrorStatus;
import nilo.gridam.domain.user.converter.UserConverter;
import nilo.gridam.domain.user.dto.UserResponseDto;
import nilo.gridam.domain.user.entity.Follow;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.user.repository.FollowRepository;
import nilo.gridam.domain.user.repository.UserRepository;
import nilo.gridam.global.exception.RestApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final FollowRepository followRepository;

    @Override
    public UserResponseDto.Follow follow(UUID userId, UUID targetId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        User target = userRepository.findById(targetId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.USER_NOT_FOUND));

        if(user==target) {
            throw new RestApiException(UserErrorStatus.SELF_FOLLOW);
        }

        if(followRepository.existsByUserIdAndTargetId(user.getId(), target.getId())) {
            throw new RestApiException(UserErrorStatus.ALREADY_FOLLOW);
        }

        Follow follow = UserConverter.toFollow(user, target);

        followRepository.save(follow);

        return UserConverter.toFollowDto(follow.getId(), target);
    }

    @Override
    public String unfollow(UUID userId, UUID targetId) {

        Follow follow = followRepository.findByUserIdAndTargetId(userId, targetId)
                .orElseThrow(() -> new RestApiException(UserErrorStatus.FOLLOW_NOT_FOUND));

        followRepository.delete(follow);

        return "팔로우가 해제되었습니다.";
    }
}
