package pe.gad.ecommerce.userservice.domain.model;

import lombok.Data;

import java.util.UUID;


@Data
public class UserRoles {
    private String userId;
    private String roleId;
    private UUID wa;
}
