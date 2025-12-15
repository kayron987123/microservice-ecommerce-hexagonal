package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.RoleEntity;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepository extends JpaRepository<RoleEntity, UUID> {
    Optional<RoleEntity> findRoleEntityByName(String roleName);
}
