package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.AddressEntity;

import java.util.List;
import java.util.UUID;

public interface AddressRepository extends JpaRepository<AddressEntity, UUID> {
    List<AddressEntity> getAddressEntitiesByUserId(UUID userId);
}
