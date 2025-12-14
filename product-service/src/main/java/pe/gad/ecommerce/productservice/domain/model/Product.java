package pe.gad.ecommerce.productservice.domain.model;

import lombok.Data;
import pe.gad.ecommerce.productservice.domain.enums.ProductStatus;
import pe.gad.ecommerce.productservice.domain.exception.InvalidProductPriceException;
import pe.gad.ecommerce.productservice.domain.exception.InvalidProductStateException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Product {
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private String sku;
    private Category category;
    private ProductStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<ProductImage> images;

    public void updatePrice(BigDecimal newPrice) {
        if (newPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidProductPriceException("The price cannot be negative. Value received: " + newPrice);
        }
        this.price = newPrice;
        this.updatedAt = LocalDateTime.now();
    }

    public void addImage(ProductImage image) {
        if (image == null) return;
        if (this.images.isEmpty()) {
            image.setIsPrimary(true);
        } else {
            if (Boolean.TRUE.equals(image.getIsPrimary())) {
                this.images.forEach(img -> img.setIsPrimary(false));
            }
        }
        this.images.add(image);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeImage(String imageId) {
        boolean wasPrimary = this.images.stream()
                .anyMatch(img -> img.getId().equals(imageId) && Boolean.TRUE.equals(img.getIsPrimary()));

        this.images.removeIf(img -> img.getId().equals(imageId));

        if (wasPrimary && !this.images.isEmpty()) {
            this.images.getFirst().setIsPrimary(true);
        }
    }

    public void activate() {
        if (this.price == null || this.images.isEmpty()) {
            throw new InvalidProductStateException("The product cannot be activated because it is incomplete (missing price or images).");
        }
        this.status = ProductStatus.ACTIVE;
    }
}
