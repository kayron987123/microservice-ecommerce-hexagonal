package pe.gad.ecommerce.productservice.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pe.gad.ecommerce.productservice.application.ports.input.ProductServicePort;
import pe.gad.ecommerce.productservice.application.ports.input.dto.*;
import pe.gad.ecommerce.productservice.application.ports.output.ProductPersistencePort;
import pe.gad.ecommerce.productservice.application.query.ProductSearchQuery;
import pe.gad.ecommerce.productservice.domain.enums.ProductStatus;
import pe.gad.ecommerce.productservice.domain.exception.ProductNotFoundException;
import pe.gad.ecommerce.productservice.domain.model.Product;

import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService implements ProductServicePort {
    public static final String DEFAULT_SORT_BY = "createdAt";
    private final ProductPersistencePort productPersistencePort;

    @Override
    public PaginatedResponse<ProductDto> getProductListWithFiltersAndPagination(PaginationFilter paginationFilter, ProductFilterParams filterParams) {
        log.info("PaginationFilter: {}", paginationFilter);
        log.info("ProductFilterParams: {}", filterParams);
        ProductSearchQuery query = ProductSearchQuery.builder()
                .name(filterParams.name())
                .description(filterParams.description())
                .minPrice(filterParams.minPrice())
                .maxPrice(filterParams.maxPrice())
                .category(filterParams.category())
                .status(ProductStatus.ACTIVE.name())
                .build();

        Sort.Direction direction = resolveSortDirection(paginationFilter.sortDirection());

        String sortBy = DEFAULT_SORT_BY;
        if (paginationFilter.sortBy() != null && !paginationFilter.sortBy().isEmpty()) {
            sortBy = paginationFilter.sortBy();
        }

        Sort.Order order = new Sort.Order(direction, sortBy).ignoreCase();

        PageRequest pageRequest = PageRequest.of(
                paginationFilter.pageNumber(),
                paginationFilter.pageSize(),
                Sort.by(order)
        );

        Page<Product> productPage = productPersistencePort.getPageProductsFiltered(pageRequest, query);
        List<ProductDto> productDtoList = productPage.stream()
                .map(this::getProductDto)
                .toList();

        return new PaginatedResponse<>(productDtoList, productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast());
    }

    private ProductDto getProductDto(Product product) {
        List<ProductImageDto> productImageDtoList = product.getImages().stream()
                .map(image -> ProductImageDto.builder()
                        .id(image.getId())
                        .imageUrl(image.getImageUrl())
                        .isPrimary(image.getIsPrimary())
                        .displayOrder(image.getDisplayOrder())
                        .build())
                .toList();

        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .sku(product.getSku())
                .category(product.getCategory())
                .status(product.getStatus())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .images(productImageDtoList)
                .build();
    }

    @Override
    public ProductDto getProductById(String productId) {
        Product product = productPersistencePort.getProductById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + productId + " not found"));

        return getProductDto(product);
    }

    private Sort.Direction resolveSortDirection(String sortDirection) {
        if (!StringUtils.hasText(sortDirection)) {
            return Sort.Direction.ASC;
        }
        try {
            return Sort.Direction.fromString(sortDirection);
        } catch (IllegalArgumentException e) {
            log.warn("Invalid sort direction: '{}'. Defaulting to ASC.", sortDirection);
            return Sort.Direction.ASC;
        }
    }
}
