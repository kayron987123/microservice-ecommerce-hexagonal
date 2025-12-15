package pe.gad.ecommerce.userservice.application.ports.output;

import pe.gad.ecommerce.userservice.domain.model.Role;

import java.util.Optional;

public interface RolePersistencePort {
    Optional<Role> getRoleByName(String roleName);
}
