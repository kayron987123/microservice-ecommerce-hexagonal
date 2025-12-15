package pe.gad.ecommerce.userservice.domain.model;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class Address {
    private String id;
    private String street;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private Boolean isDefault;
}
