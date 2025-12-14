package pe.gad.ecommerce.inventoryservice.infrastructure.adapters.output.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "inventories")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class InventoryEntity extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String sku;

    private Integer quantity;

    @Column(name = "reserved_quantity")
    private Integer reservedQuantity;

    @Version
    private Long version;

    @Column(name = "last_updated", nullable = false)
    @LastModifiedDate
    private LocalDateTime lastUpdated;
}
