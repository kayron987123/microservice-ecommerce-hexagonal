package pe.gad.ecommerce.inventoryservice.domain.model;

import lombok.*;
import pe.gad.ecommerce.inventoryservice.domain.exception.InsufficientStockException;

import java.time.LocalDateTime;

@Data
public class Inventory {
    private String id;
    private String sku;
    private Integer quantity;
    private Integer reservedQuantity;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;

    public Integer getAvailableStock() {
        return this.quantity - this.reservedQuantity;
    }

    public void restock(Integer amount) {
        if (amount < 0) {
            throw new InsufficientStockException("The quantity to be replenished must be positive");
        }
        this.quantity += amount;
        this.lastUpdated = LocalDateTime.now();
    }

    public void reserveStock(Integer amount){
        if (amount <= 0){
            throw new InsufficientStockException("The amount to be reserved must be positive");
        }
        if (getAvailableStock() < amount) {
            throw new InsufficientStockException("Insufficient stock for SKU: " + sku);
        }
        this.reservedQuantity += amount;
        this.lastUpdated = LocalDateTime.now();
    }

    public void confirmSale(Integer amount){
        this.reservedQuantity -= amount;
        this.quantity -= amount;
        this.lastUpdated = LocalDateTime.now();
    }

    public void cancelReservation(Integer amount){
        this.reservedQuantity -= amount;
        if (this.reservedQuantity < 0){
            this.reservedQuantity = 0;
        }
        this.lastUpdated = LocalDateTime.now();
    }
}
