package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.gad.ecommerce.userservice.application.ports.output.UserPersistencePort;
import pe.gad.ecommerce.userservice.domain.model.User;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.UserEntity;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.mapper.UserMapper;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserPersistencePort {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public User saveUser(User user) {
        UserEntity userEntity = userMapper.userToUserEntity(user);
        UserEntity savedEntity = userRepository.save(userEntity);
        return userMapper.userEntityToUser(savedEntity);
    }

    @Override
    public Boolean userExistsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
