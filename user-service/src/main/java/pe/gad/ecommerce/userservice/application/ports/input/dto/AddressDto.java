package pe.gad.ecommerce.userservice.application.ports.input.dto;

import lombok.Builder;

@Builder
public record AddressDto(
        String id,
        String street,
        String city,
        String state,
        String postalCode,
        String country,
        Boolean isDefault
) {
}
