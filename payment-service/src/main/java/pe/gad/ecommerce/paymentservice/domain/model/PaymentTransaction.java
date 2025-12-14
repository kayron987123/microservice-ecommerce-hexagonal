package pe.gad.ecommerce.paymentservice.domain.model;

import lombok.Data;
import pe.gad.ecommerce.paymentservice.domain.enums.TransactionType;

import java.math.BigDecimal;

@Data
public class PaymentTransaction {
    private String id;
    private Payment payment;
    private TransactionType transactionType;
    private BigDecimal amount;
    private String status;
    private String responseCode;
    private String responseMessage;
}
