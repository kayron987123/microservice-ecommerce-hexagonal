package pe.gad.ecommerce.notificationservice.domain.model;

import lombok.Data;
import pe.gad.ecommerce.notificationservice.domain.enums.NotificationType;

import java.time.LocalDateTime;

@Data
public class NotificationTemplate {
    private String id;
    private String name;
    private NotificationType type;
    private String subject;
    private String templateContent;
    private LocalDateTime createdAt;
}
