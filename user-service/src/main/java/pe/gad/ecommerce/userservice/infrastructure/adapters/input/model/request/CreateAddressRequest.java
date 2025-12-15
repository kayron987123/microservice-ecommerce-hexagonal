package pe.gad.ecommerce.userservice.infrastructure.adapters.input.model.request;

public record CreateAddressRequest(
        String street,
        String city,
        String state,
        String postalCode,
        String country,
        Boolean isDefault
) {
}
