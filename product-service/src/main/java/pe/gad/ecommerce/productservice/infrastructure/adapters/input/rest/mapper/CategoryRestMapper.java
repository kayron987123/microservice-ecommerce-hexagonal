package pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pe.gad.ecommerce.productservice.domain.model.Category;
import pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.dto.CategorySummaryDto;
import pe.gad.ecommerce.productservice.infrastructure.adapters.input.rest.model.dto.ParentSummaryDto;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.WARN)
public interface CategoryRestMapper {

    @Mapping(source = "parent", target = "parent")
    CategorySummaryDto categoryToCategorySummaryDto(Category category);

    ParentSummaryDto categoryParentToParentSummary(Category category);
}
