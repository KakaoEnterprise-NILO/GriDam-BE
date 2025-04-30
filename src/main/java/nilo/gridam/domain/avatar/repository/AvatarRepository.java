package nilo.gridam.domain.avatar.repository;

import nilo.gridam.domain.avatar.entity.Avatar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvatarRepository extends JpaRepository<Avatar, Long> {

}
