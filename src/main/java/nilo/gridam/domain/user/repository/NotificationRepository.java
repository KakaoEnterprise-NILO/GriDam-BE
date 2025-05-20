package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long>, NotificationCustomRepository {

}
