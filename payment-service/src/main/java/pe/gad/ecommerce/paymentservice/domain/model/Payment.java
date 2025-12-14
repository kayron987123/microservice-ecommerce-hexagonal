package pe.gad.ecommerce.paymentservice.domain.model;

import lombok.Data;
import pe.gad.ecommerce.paymentservice.domain.enums.PaymentMethod;
import pe.gad.ecommerce.paymentservice.domain.enums.PaymentStatus;
import pe.gad.ecommerce.paymentservice.domain.enums.TransactionType;
import pe.gad.ecommerce.paymentservice.domain.exception.InvalidPaymentAmountException;
import pe.gad.ecommerce.paymentservice.domain.exception.InvalidPaymentStateException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Payment {
    private String id;
    private String paymentReference;
    private String orderId;
    private String userId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private List<PaymentTransaction> transactions;
    private LocalDateTime createdAt;

    public void completePayment(PaymentTransaction transaction) {
        if (this.status != PaymentStatus.PENDING && this.status != PaymentStatus.AUTHORIZED) {
            throw new InvalidPaymentStateException("Payment cannot be completed from its current state: " + this.status);
        }

        addTransaction(transaction);

        if ("SUCCESS".equals(transaction.getStatus())){
            this.status = PaymentStatus.COMPLETED;
        } else {
            this.status = PaymentStatus.FAILED;
        }
    }

    public void refund(BigDecimal refundAmount) {
        if (this.status != PaymentStatus.COMPLETED) {
            throw new InvalidPaymentStateException("Unable to complete payment that is in status: " + this.status);
        }

        if (refundAmount.compareTo(this.amount) > 0) {
            throw new InvalidPaymentAmountException("The refund amount (" + refundAmount + ") exceeds the original payment total (" + this.amount + ")");
        }
    }

    public void markAsRefunded(PaymentTransaction refundTransaction) {
        if (refundTransaction.getTransactionType() != TransactionType.REFUND) {
            throw new InvalidPaymentStateException("Transaction is not a refund transaction.");
        }
        addTransaction(refundTransaction);
        this.status = PaymentStatus.REFUNDED;
    }

    public void addTransaction(PaymentTransaction transaction) {
        if (transaction == null) return;
        this.transactions.add(transaction);
    }
}
