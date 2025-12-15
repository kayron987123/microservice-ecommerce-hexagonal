package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.productservice.application.ports.input.dto.ProductDto;
import pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.dto.ProductSummaryDto;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper.CategoryMapper;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.mapper.ProductImageMapper;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN,
        uses = {CategoryMapper.class, ProductImageMapper.class})
public interface ProductRestMapper {


    ProductSummaryDto productDtoToSummaryDto(ProductDto productDto);
}
