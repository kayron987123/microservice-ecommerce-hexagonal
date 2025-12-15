package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.dto;

import pe.gad.ecommerce.productservice.application.ports.input.dto.ProductImageDto;
import pe.gad.ecommerce.productservice.domain.enums.ProductStatus;

import java.math.BigDecimal;
import java.util.List;

public record ProductSummaryDto(
        String id,
        String name,
        String description,
        BigDecimal price,
        CategorySummaryDto category,
        ProductStatus status,
        List<ProductImageDto>images
) {
}
