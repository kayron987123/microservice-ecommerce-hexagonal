package pe.gad.ecommerce.order_service.domain.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItem {
    private String id;
    private String productId;
    private String productSku;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
