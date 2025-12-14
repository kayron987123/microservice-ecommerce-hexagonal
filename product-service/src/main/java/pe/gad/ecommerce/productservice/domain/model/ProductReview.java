package pe.gad.ecommerce.productservice.domain.model;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ProductReview {
    private String id;
    private String productId;
    private String userId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdDate;
}
