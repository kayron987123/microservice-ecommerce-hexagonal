package pe.gad.ecommerce.productservice.application.ports.input.dto;

import lombok.Builder;
import pe.gad.ecommerce.productservice.domain.enums.ProductStatus;
import pe.gad.ecommerce.productservice.domain.model.Category;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
public record ProductDto(
        String id,
        String name,
        String description,
        BigDecimal price,
        String sku,
        Category category,
        ProductStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<ProductImageDto>images
) {
}
