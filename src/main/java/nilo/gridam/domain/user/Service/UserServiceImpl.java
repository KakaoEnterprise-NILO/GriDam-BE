package nilo.gridam.domain.user.Service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.amazonaws.services.ec2.model.PrincipalType.User;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // 모든 사용자 ID 조회
    @Override
    public List<UUID> getAllUserIds() {
        return userRepository.findAllUserIds();

    }
}
