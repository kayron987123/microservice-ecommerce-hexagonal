package pe.gad.ecommerce.productservice.application.ports.output;

import pe.gad.ecommerce.productservice.domain.model.Category;

import java.util.List;

public interface CategoryPersistencePort {
    List<Category> findAllCategories();
}
