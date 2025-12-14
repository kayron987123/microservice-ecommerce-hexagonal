package pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.specification;

import jakarta.persistence.criteria.*;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.entities.CategoryEntity;
import pe.gad.ecommerce.productservice.infrastructure.adapters.output.persistence.entities.ProductEntity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class SearchProductSpecification implements Specification<ProductEntity> {
    private String name;
    private String description;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private String category;
    private String status;

    @Override
    public @Nullable Predicate toPredicate(Root<ProductEntity> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
        List<Predicate> predicates = new ArrayList<>();

        if (StringUtils.hasText(name)) {
            Expression<String> nameToLowerCase = criteriaBuilder.lower(root.get("name"));
            Predicate nameLikePredicate = criteriaBuilder.like(nameToLowerCase, "%".concat(name.toLowerCase().concat("%")));
            predicates.add(nameLikePredicate);
        }

        if (StringUtils.hasText(description)) {
            Expression<String> descriptionToLowerCase = criteriaBuilder.lower(root.get("description"));
            Predicate descriptionLikePredicate = criteriaBuilder.like(descriptionToLowerCase, "%".concat(description.toLowerCase().concat("%")));
            predicates.add(descriptionLikePredicate);
        }

        if (minPrice != null && !minPrice.equals(BigDecimal.ZERO)) {
            Predicate priceGreaterThanEqualPredicate = criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice);
            predicates.add(priceGreaterThanEqualPredicate);
        }

        if (maxPrice != null && !maxPrice.equals(BigDecimal.ZERO)) {
            Predicate priceLessThanEqualPredicate = criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice);
            predicates.add(priceLessThanEqualPredicate);
        }

        Join<ProductEntity, CategoryEntity> productCategoryJoin = root.join("category");
        if (StringUtils.hasText(category)) {
            Expression<String> categoryNameToLowerCase = criteriaBuilder.lower(productCategoryJoin.get("name"));
            Predicate categoryNameLikePredicate = criteriaBuilder.like(categoryNameToLowerCase, "%".concat(category.toLowerCase().concat("%")));
            predicates.add(categoryNameLikePredicate);
        }

        if (StringUtils.hasText(status)) {
            Predicate statusEqualPredicate = criteriaBuilder.equal(root.get("status"), status);
            predicates.add(statusEqualPredicate);
        }
        return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
    }
}
