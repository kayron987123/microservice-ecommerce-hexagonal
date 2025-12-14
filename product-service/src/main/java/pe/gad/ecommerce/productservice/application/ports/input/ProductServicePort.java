package pe.gad.ecommerce.productservice.application.ports.input;

import pe.gad.ecommerce.productservice.application.ports.input.dto.*;


public interface ProductServicePort {
    PaginatedResponse<ProductDto> getProductListWithFiltersAndPagination(PaginationFilter paginationFilter, ProductFilterParams filterParams);
    ProductDto getProductById(String productId);
}
