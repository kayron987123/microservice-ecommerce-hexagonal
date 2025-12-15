package pe.gad.ecommerce.userservice.application.ports.input.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record UserDto(
        String id,
        String email,
        String firstName,
        String lastName,
        String phone,
        List<AddressDto> addresses
) {
}
