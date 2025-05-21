package nilo.gridam.domain.user.Service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface UserService {
    List<UUID> getAllUserIds();
}
