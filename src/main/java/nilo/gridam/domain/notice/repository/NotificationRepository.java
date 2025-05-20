package nilo.gridam.domain.notice.repository;

import nilo.gridam.domain.notice.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long>, NotificationCustomRepository {

}
