package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Family;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FamilyRepository extends JpaRepository<Family, Long> {
    Optional<Family> findByCode(String code);
}
