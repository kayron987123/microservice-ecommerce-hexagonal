package pe.gad.ecommerce.userservice.application.ports.output;

import pe.gad.ecommerce.userservice.domain.model.User;

public interface UserPersistencePort {
    User saveUser(User user);
    Boolean userExistsByEmail(String email);
}
