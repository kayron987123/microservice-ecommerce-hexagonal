package pe.gad.ecommerce.productservice.application.ports.input;

import pe.gad.ecommerce.productservice.application.ports.input.dto.CategoryTreeDto;

import java.util.List;

public interface CategoryServicePort {
    List<CategoryTreeDto> getCategoryTree();
}
