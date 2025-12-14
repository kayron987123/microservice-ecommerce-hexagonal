package pe.gad.ecommerce.order_service.domain.model;

import lombok.Data;
import pe.gad.ecommerce.order_service.domain.enums.OrderStatus;
import pe.gad.ecommerce.order_service.domain.exception.InvalidOrderStateException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Order {
    private String id;
    private String orderNumber;
    private String userId;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private String paymentMethod;
    private Address shippingAddress;
    private List<OrderItem> items;
    private LocalDateTime createdAt;

    public Order() {
        this.items = new ArrayList<>();
        this.totalAmount = BigDecimal.ZERO;
        this.status = OrderStatus.PENDING;
    }

    public void addItem(OrderItem item) {
        if (this.status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException("Unable to add items to an order that is not pending");
        }
        this.items.add(item);
        calculateTotal();
    }

    public void removeItem(String productId) {
        if (this.status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException("Unable to delete items from a processed order");
        }
        this.items.removeIf(item -> item.getProductId().equals(productId));
        calculateTotal();
    }

    public void calculateTotal() {
        this.totalAmount = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void markAsPaid() {
        if (this.status == OrderStatus.PENDING) {
            this.status = OrderStatus.PAID;
        }
    }

    public void markAsShipped() {
        if (this.status == OrderStatus.PAID) {
            this.status = OrderStatus.SHIPPED;
        }
    }

    public void cancel() {
        if (this.status == OrderStatus.SHIPPED || this.status == OrderStatus.PAID) {
            this.status = OrderStatus.CANCELLED;
        } else {
            throw new InvalidOrderStateException("Unable to cancel an order already shipped");
        }
    }
}
