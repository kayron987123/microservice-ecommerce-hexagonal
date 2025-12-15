package pe.gad.ecommerce.productservice.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.gad.ecommerce.productservice.application.ports.input.CategoryServicePort;
import pe.gad.ecommerce.productservice.application.ports.input.dto.CategoryTreeDto;
import pe.gad.ecommerce.productservice.application.ports.output.CategoryPersistencePort;
import pe.gad.ecommerce.productservice.domain.model.Category;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService implements CategoryServicePort {
    private final CategoryPersistencePort categoryPersistencePort;

    @Override
    public List<CategoryTreeDto> getCategoryTree() {
        List<Category> categoryList = categoryPersistencePort.findAllCategories();

        return categoryList.stream()
                .filter(cat -> cat.getParent() == null)
                .map(rootCat -> mapToTreeDto(rootCat, categoryList))
                .toList();
    }

    private CategoryTreeDto mapToTreeDto(Category current, List<Category> allCategories) {
        List<CategoryTreeDto> children = allCategories.stream()
                .filter(cat -> cat.getParent() != null && cat.getParent().getId().equals(current.getId()))
                .map(child -> mapToTreeDto(child, allCategories))
                .toList();

        return CategoryTreeDto.builder()
                .id(current.getId())
                .name(current.getName())
                .description(current.getDescription())
                .children(children)
                .build();
    }
}



