package pe.gad.ecommerce.productservice.application.ports.output;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.gad.ecommerce.productservice.application.query.ProductSearchQuery;
import pe.gad.ecommerce.productservice.domain.model.Product;

import java.util.Optional;

public interface ProductPersistencePort {
    Optional<Product> getProductById(String productId);

    Page<Product> getPageProductsFiltered(Pageable pageable, ProductSearchQuery query);
}
