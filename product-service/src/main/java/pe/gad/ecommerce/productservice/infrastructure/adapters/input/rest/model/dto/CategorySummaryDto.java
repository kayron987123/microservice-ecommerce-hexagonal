package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.dto;

public record CategorySummaryDto(
        String id,
        String name,
        ParentSummaryDto parent
) {
}
