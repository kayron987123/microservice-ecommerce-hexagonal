package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.*;
import pe.gad.ecommerce.userservice.domain.model.User;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.UserEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "roles", ignore = true)
    UserEntity userToUserEntity(User user);

    User userEntityToUser(UserEntity userEntity);

    @AfterMapping
    default void linkAddresses(@MappingTarget UserEntity userEntity){
        if (userEntity.getAddresses() != null) {
            userEntity.getAddresses().forEach(addressEntity -> addressEntity.setUser(userEntity));
        }
    }
}
