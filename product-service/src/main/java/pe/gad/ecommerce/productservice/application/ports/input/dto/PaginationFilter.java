package pe.gad.ecommerce.productservice.application.ports.input.dto;

public record PaginationFilter(
        int pageNumber,
        int pageSize,
        String sortBy,
        String sortDirection
) {
}
