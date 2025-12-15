package pe.gad.ecommerce.userservice.application.ports.input;

import pe.gad.ecommerce.userservice.application.ports.input.dto.CreateUserCommand;
import pe.gad.ecommerce.userservice.application.ports.input.dto.UserDto;

public interface UserServicePort {
    UserDto createUser(CreateUserCommand command);
}
