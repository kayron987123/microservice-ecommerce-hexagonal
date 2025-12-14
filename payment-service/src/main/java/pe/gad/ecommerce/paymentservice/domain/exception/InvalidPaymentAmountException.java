package pe.gad.ecommerce.paymentservice.domain.exception;

public class InvalidPaymentAmountException extends RuntimeException{
    public InvalidPaymentAmountException(String message) {
        super(message);
    }
}
