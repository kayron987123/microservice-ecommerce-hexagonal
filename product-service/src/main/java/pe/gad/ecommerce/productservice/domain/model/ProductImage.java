package pe.gad.ecommerce.productservice.domain.model;

import lombok.Data;


@Data
public class ProductImage {
    private String id;
    private String imageUrl;
    private Boolean isPrimary;
    private Integer displayOrder;
}
