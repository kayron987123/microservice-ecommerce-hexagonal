package pe.gad.ecommerce.productservice.application.ports.input.dto;

import lombok.Builder;

@Builder
public record ProductImageDto(
        String id,
        String imageUrl,
        Boolean isPrimary,
        Integer displayOrder
) {
}
