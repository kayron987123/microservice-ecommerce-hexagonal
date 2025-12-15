package pe.gad.ecommerce.userservice.domain.exception;

public class RoleNotFoundException extends RuntimeException{
    public RoleNotFoundException(String roleName) {
        super(roleName);
    }
}
