package pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.productservice.domain.model.ProductImage;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.entities.ProductImageEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN)
public interface ProductImageMapper {

    @Mapping(target = "id", expression = "java(productImageEntity.getId().toString())")
    ProductImage productImageEntityToModel(ProductImageEntity productImageEntity);
}
