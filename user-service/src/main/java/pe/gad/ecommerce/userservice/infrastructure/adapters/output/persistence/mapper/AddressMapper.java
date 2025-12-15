package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.userservice.domain.model.Address;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.AddressEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN)
public interface AddressMapper {

    @Mapping(target = "id", ignore = true)
    AddressEntity addressToAddressEntity(Address address);

    @Mapping(target = "id", expression = "java(addressEntity.getId().toString())")
    Address addressEntityToAddress(AddressEntity addressEntity);
}
