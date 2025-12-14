package pe.gad.ecommerce.productservice.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Category {
    private String id;
    private String name;
    private String description;
    private Category parent;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
