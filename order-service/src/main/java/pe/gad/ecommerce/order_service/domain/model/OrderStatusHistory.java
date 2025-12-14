package pe.gad.ecommerce.order_service.domain.model;

import lombok.Data;
import pe.gad.ecommerce.order_service.domain.enums.OrderStatus;

import java.time.LocalDateTime;

@Data
public class OrderStatusHistory {
    private String id;
    private String orderId;
    private OrderStatus oldStatus;
    private OrderStatus newStatus;
    private LocalDateTime createdAt;
}
