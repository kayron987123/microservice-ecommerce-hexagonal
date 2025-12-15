package pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.gad.ecommerce.userservice.application.ports.output.AddressPersistencePort;
import pe.gad.ecommerce.userservice.domain.exception.UserNotFoundException;
import pe.gad.ecommerce.userservice.domain.model.Address;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.AddressEntity;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.entities.UserEntity;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.mapper.AddressMapper;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.repository.AddressRepository;
import pe.gad.ecommerce.userservice.infrastructure.adapters.output.persistence.repository.UserRepository;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AddressPersistenceAdapter implements AddressPersistencePort {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final AddressMapper addressMapper;

    @Override
    public Address saveAddress(Address address, UUID userId) {
        AddressEntity addressEntity = addressMapper.addressToAddressEntity(address);
        UserEntity userFound = findUserEntityById(userId);
        addressEntity.setUser(userFound);
        AddressEntity savedEntity = addressRepository.save(addressEntity);
        return addressMapper.addressEntityToAddress(savedEntity);
    }

    @Override
    public List<Address> getAddressesByUserId(UUID userId) {
        return addressRepository.getAddressEntitiesByUserId(userId)
                .stream()
                .map(addressMapper::addressEntityToAddress)
                .toList();
    }

    private UserEntity findUserEntityById(UUID id){
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }
}
