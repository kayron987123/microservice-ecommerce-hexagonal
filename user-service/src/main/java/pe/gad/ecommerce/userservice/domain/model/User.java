package pe.gad.ecommerce.userservice.domain.model;

import lombok.Data;
import pe.gad.ecommerce.userservice.domain.enums.UserStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Data
public class User {
    private String id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phone;
    private UserStatus status;
    private List<Address> addresses;
    private Set<Role> roles;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void activate() {
        this.status = UserStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void addAddress(Address address) {
        if (addresses == null) return;
        if (this.addresses.isEmpty()) {
            address.setIsDefault(true);
        } else {
            if (Boolean.TRUE.equals(address.getIsDefault())) {
                this.addresses.forEach(addr -> addr.setIsDefault(false));
            }
        }
        this.addresses.add(address);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeAddress(String addressId) {
        this.addresses.removeIf(address -> address.getId().equals(addressId));
        this.updatedAt = LocalDateTime.now();
    }

    public void assignRole(String roleName) {
        this.roles.removeIf(role -> role.getName().equals(roleName));
        this.updatedAt = LocalDateTime.now();
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }
}
