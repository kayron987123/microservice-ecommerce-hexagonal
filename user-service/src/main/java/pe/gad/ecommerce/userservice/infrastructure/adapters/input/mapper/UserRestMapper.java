package pe.gad.ecommerce.userservice.infrastructure.adapters.input.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.userservice.application.ports.input.dto.CreateUserCommand;
import pe.gad.ecommerce.userservice.infrastructure.adapters.input.model.request.CreateUserRequest;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN)
public interface UserRestMapper {
    CreateUserCommand createUserRequestToCommand(CreateUserRequest request);
}
