package pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.productservice.domain.model.Product;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.entities.ProductEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN,
        uses = {CategoryMapper.class, ProductImageMapper.class})
public interface ProductMapper {

    @Mapping(target = "id", expression = "java(productEntity.getId().toString())")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "images", source = "images")
    Product productEntityToModel(ProductEntity productEntity);
}
