package pe.gad.ecommerce.productservice.application.query;


import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductSearchQuery(
        String name,
        String description,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String category,
        String status
) {

}
