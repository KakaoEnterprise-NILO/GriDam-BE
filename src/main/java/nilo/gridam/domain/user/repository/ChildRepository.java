package nilo.gridam.domain.user.repository;

import nilo.gridam.domain.user.entity.Child;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

public interface ChildRepository extends JpaRepository<Child, UUID> {
}
