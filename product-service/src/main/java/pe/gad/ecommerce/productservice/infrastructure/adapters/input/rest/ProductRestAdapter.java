package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.gad.ecommerce.productservice.application.ports.input.ProductServicePort;
import pe.gad.ecommerce.productservice.application.ports.input.dto.PaginatedResponse;
import pe.gad.ecommerce.productservice.application.ports.input.dto.PaginationFilter;
import pe.gad.ecommerce.productservice.application.ports.input.dto.ProductDto;
import pe.gad.ecommerce.productservice.application.ports.input.dto.ProductFilterParams;

import java.math.BigDecimal;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductRestAdapter {
    private final ProductServicePort productServicePort;

    @GetMapping
    public ResponseEntity<?> getProductsPaginatedAndFiltered(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "10") int size,
                                                             @RequestParam(defaultValue = "createdAt") String sortBy,
                                                             @RequestParam(defaultValue = "asc") String sortDirection,
                                                             @RequestParam(required = false) String name,
                                                             @RequestParam(required = false) String description,
                                                             @RequestParam(required = false) BigDecimal minPrice,
                                                             @RequestParam(required = false) BigDecimal maxPrice,
                                                             @RequestParam(required = false) String category) {

        PaginationFilter paginationFilter = new PaginationFilter(page, size, sortBy, sortDirection);
        ProductFilterParams productFilterParams = new ProductFilterParams(name, description, minPrice, maxPrice, category);
        PaginatedResponse<ProductDto> productDtoPaginatedResponse = productServicePort.getProductListWithFiltersAndPagination(paginationFilter,
                productFilterParams);

        return ResponseEntity.ok(productDtoPaginatedResponse);
    }
}
