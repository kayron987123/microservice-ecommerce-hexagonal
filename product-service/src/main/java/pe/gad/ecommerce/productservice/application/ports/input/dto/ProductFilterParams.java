package pe.gad.ecommerce.productservice.application.ports.input.dto;

import java.math.BigDecimal;

public record ProductFilterParams(
    String name,
    String description,
    BigDecimal minPrice,
    BigDecimal maxPrice,
    String category
) {
}
