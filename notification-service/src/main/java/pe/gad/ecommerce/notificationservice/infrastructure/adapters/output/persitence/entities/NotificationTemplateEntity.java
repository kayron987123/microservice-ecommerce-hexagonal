package pe.gad.ecommerce.notificationservice.infrastructure.adapters.output.persitence.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.LastModifiedDate;
import pe.gad.ecommerce.notificationservice.domain.enums.NotificationType;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "notification_templates")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class NotificationTemplateEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private NotificationType type;

    private String subject;

    @Column(name = "template_content")
    private String templateContent;

    @Column(name = "updated_at", nullable = false)
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
