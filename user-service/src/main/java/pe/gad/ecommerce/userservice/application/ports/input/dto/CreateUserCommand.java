package pe.gad.ecommerce.userservice.application.ports.input.dto;


public record CreateUserCommand(
        String email,
        String password,
        String firstName,
        String lastName,
        String phone,
        AddressCommand address
) {
}
