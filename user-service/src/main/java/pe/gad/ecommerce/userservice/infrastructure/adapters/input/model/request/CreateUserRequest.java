package pe.gad.ecommerce.userservice.infrastructure.adapters.input.model.request;

public record CreateUserRequest(
        String email,
        String password,
        String firstName,
        String lastName,
        String phone,
        CreateAddressRequest address
) {
}
