package pe.gad.ecommerce.notificationservice.domain.model;

import lombok.Data;
import pe.gad.ecommerce.notificationservice.domain.enums.NotificationStatus;
import pe.gad.ecommerce.notificationservice.domain.enums.NotificationType;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Notification {
    private String id;
    private UUID userId;
    private NotificationType type;
    private String subject;
    private String message;
    private NotificationStatus status;
    private String recipientEmail;
    private LocalDateTime sentAt;
    private String errorMessage;
    private Integer retryCount;
    private LocalDateTime createdAt;

    public void markAsSent() {
        this.status = NotificationStatus.SENT;
        this.sentAt = LocalDateTime.now();
        this.errorMessage = null;
    }

    public void markAsFailed(String error) {
        this.status = NotificationStatus.FAILED;
        this.errorMessage = error;
        this.retryCount = (this.retryCount == null ? 0 : this.retryCount) + 1;
    }

    public boolean canRetry(int maxRetries){
        return this.status == NotificationStatus.FAILED &&
                (this.retryCount == null || this.retryCount < maxRetries);
    }
}
