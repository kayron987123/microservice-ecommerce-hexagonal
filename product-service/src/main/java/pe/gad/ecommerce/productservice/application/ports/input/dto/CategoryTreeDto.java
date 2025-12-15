package pe.gad.ecommerce.productservice.application.ports.input.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record CategoryTreeDto(
        String id,
        String name,
        String description,
        List<CategoryTreeDto> children
) {
}
