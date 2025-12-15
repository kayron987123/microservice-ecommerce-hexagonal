package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
import pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.mapper.ProductRestMapper;
import pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.dto.ProductSummaryDto;
import pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.response.DataResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductRestAdapter {
    private final ProductServicePort productServicePort;
    private final ProductRestMapper productRestMapper;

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

        List<ProductSummaryDto> productSummaryDtoList = productDtoPaginatedResponse.content()
                .stream()
                .map(productRestMapper::productDtoToSummaryDto)
                .toList();

        PaginatedResponse<ProductSummaryDto> productSummaryDtoPaginatedResponse = new PaginatedResponse<>(
                productSummaryDtoList,
                productDtoPaginatedResponse.pageNumber(),
                productDtoPaginatedResponse.pageSize(),
                productDtoPaginatedResponse.totalElements(),
                productDtoPaginatedResponse.totalPages(),
                productDtoPaginatedResponse.isLast()
        );

        DataResponse<PaginatedResponse<ProductSummaryDto>> productSummaryDtoDataResponse = DataResponse.<PaginatedResponse<ProductSummaryDto>>builder()
                .status(HttpStatus.OK.value())
                .message("Products retrieved successfully")
                .data(productSummaryDtoPaginatedResponse)
                .timestamp(LocalDateTime.now().toString())
                .build();

        return ResponseEntity.ok(productSummaryDtoDataResponse);
    }
}
