package nilo.gridam.domain.Image.repository;

import nilo.gridam.domain.Image.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
