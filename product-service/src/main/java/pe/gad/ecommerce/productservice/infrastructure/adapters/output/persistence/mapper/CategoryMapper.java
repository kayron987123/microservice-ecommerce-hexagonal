package pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.productservice.domain.model.Category;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.entities.CategoryEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN,
        uses = {CategoryMapper.class})
public interface CategoryMapper {

    @Mapping(target = "id", expression = "java(categoryEntity.getId().toString())")
    @Mapping(target = "parent", source = "parent")
    Category categoryEntityToModel(CategoryEntity categoryEntity);
}
