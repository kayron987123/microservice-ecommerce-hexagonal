package pe.gad.ecommerce.userservice.application.ports.output;

import pe.gad.ecommerce.userservice.domain.model.Address;

import java.util.List;
import java.util.UUID;

public interface AddressPersistencePort {
    Address saveAddress(Address address, UUID userId);
    List<Address> getAddressesByUserId(UUID userId);
}
