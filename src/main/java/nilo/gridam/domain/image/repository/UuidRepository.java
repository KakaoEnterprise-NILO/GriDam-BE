package nilo.gridam.domain.image.repository;

import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.entity.Uuid;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UuidRepository extends JpaRepository<Uuid, Long> {
}
