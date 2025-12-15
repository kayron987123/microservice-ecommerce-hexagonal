package pe.gad.ecommerce.userservice.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.gad.ecommerce.userservice.application.ports.input.UserServicePort;
import pe.gad.ecommerce.userservice.application.ports.input.dto.AddressDto;
import pe.gad.ecommerce.userservice.application.ports.input.dto.CreateUserCommand;
import pe.gad.ecommerce.userservice.application.ports.input.dto.UserDto;
import pe.gad.ecommerce.userservice.application.ports.output.RolePersistencePort;
import pe.gad.ecommerce.userservice.application.ports.output.UserPersistencePort;
import pe.gad.ecommerce.userservice.domain.exception.RoleNotFoundException;
import pe.gad.ecommerce.userservice.domain.exception.UserAlreadyExistsException;
import pe.gad.ecommerce.userservice.domain.model.Address;
import pe.gad.ecommerce.userservice.domain.model.Role;
import pe.gad.ecommerce.userservice.domain.model.User;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserService implements UserServicePort {
    private final UserPersistencePort userPersistencePort;
    private final RolePersistencePort rolePersistencePort;
    private final PasswordEncoder passwordEncoder;
    private static final String DEFAULT_ROLE = "ROLE_USER";

    @Override
    @Transactional
    public UserDto createUser(CreateUserCommand command) {
        if (Boolean.TRUE.equals(userPersistencePort.userExistsByEmail(command.email()))){
            throw new UserAlreadyExistsException("User already exists with email: " + command.email());
        }

        Role roleFound = rolePersistencePort.getRoleByName(DEFAULT_ROLE)
                .orElseThrow(() -> new RoleNotFoundException("Default role not found: " + DEFAULT_ROLE));

        Address address = Address.builder()
                .street(command.address().street())
                .city(command.address().city())
                .state(command.address().state())
                .postalCode(command.address().postalCode())
                .country(command.address().country())
                .isDefault(command.address().isDefault())
                .build();

        User user = User.builder()
                .email(command.email())
                .password(passwordEncoder.encode(command.password()))
                .firstName(command.firstName())
                .lastName(command.lastName())
                .phone(command.phone())
                .build();

        user.activate();
        user.addAddress(address);
        user.assignRole(roleFound);

        User userSaved = userPersistencePort.saveUser(user);

        return mapToUserDto(userSaved);
    }

    private UserDto mapToUserDto(User user) {
        List<AddressDto> addressDtoList = user.getAddresses().stream()
                .map(addr -> AddressDto.builder()
                        .id(addr.getId())
                        .street(addr.getStreet())
                        .city(addr.getCity())
                        .state(addr.getState())
                        .postalCode(addr.getPostalCode())
                        .country(addr.getCountry())
                        .isDefault(addr.getIsDefault())
                        .build())
                .toList();

        return UserDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .phone(user.getPhone())
                .lastName(user.getLastName())
                .addresses(addressDtoList)
                .build();
    }
}
