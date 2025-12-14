package pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import pe.gad.ecommerce.productservice.application.ports.output.ProductPersistencePort;
import pe.gad.ecommerce.productservice.application.query.ProductSearchQuery;
import pe.gad.ecommerce.productservice.domain.exception.ProductNotFoundException;
import pe.gad.ecommerce.productservice.domain.model.Product;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.entities.ProductEntity;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper.ProductMapper;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.repository.ProductRepository;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.specification.SearchProductSpecification;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductPersistencePort {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public Optional<Product> getProductById(String productId) {
        ProductEntity productEntityFound = productRepository.findById(UUID.fromString(productId))
                .orElseThrow(() -> new ProductNotFoundException("Product with id " + productId + " not found"));

        return Optional.of(productMapper.productEntityToModel(productEntityFound));
    }

    @Override
    public Page<Product> getPageProductsFiltered(Pageable pageable, ProductSearchQuery query) {
        SearchProductSpecification productSpecification = new SearchProductSpecification(query.name(),
                query.description(), query.minPrice(), query.maxPrice(), query.category(), query.status());

        Page<ProductEntity> productFilteredPage = productRepository.findAll(productSpecification, pageable);

        return productFilteredPage.map(productMapper::productEntityToModel);
    }


}
