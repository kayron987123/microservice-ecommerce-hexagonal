package pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.gad.ecommerce.productservice.application.ports.output.CategoryPersistencePort;
import pe.gad.ecommerce.productservice.domain.model.Category;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper.CategoryMapper;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.repository.CategoryRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryPersistenceAdapter implements CategoryPersistencePort {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<Category> findAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::categoryEntityToModel)
                .toList();
    }
}
