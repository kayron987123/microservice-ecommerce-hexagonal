package pe.gad.ecommerce.userservice.application.ports.input.dto;

public record AddressCommand(
        String street,
        String city,
        String state,
        String postalCode,
        String country,
        Boolean isDefault
) {
}
