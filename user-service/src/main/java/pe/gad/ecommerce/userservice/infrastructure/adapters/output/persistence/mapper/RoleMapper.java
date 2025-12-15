package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.userservice.domain.model.Role;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.RoleEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN)
public interface RoleMapper {

    @Mapping(target = "id", expression = "java(roleEntity.getId().toString())")
    Role roleEntityToRole(RoleEntity roleEntity);
}
