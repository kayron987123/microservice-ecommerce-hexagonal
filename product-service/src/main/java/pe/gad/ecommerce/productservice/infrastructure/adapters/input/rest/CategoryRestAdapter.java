package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.gad.ecommerce.productservice.application.ports.input.CategoryServicePort;
import pe.gad.ecommerce.productservice.application.ports.input.dto.CategoryTreeDto;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryRestAdapter {
    private final CategoryServicePort categoryServicePort;

    @GetMapping("/tree")
    public ResponseEntity<List<CategoryTreeDto>> getAllCategories() {
        return ResponseEntity.ok(categoryServicePort.getCategoryTree());
    }
}
