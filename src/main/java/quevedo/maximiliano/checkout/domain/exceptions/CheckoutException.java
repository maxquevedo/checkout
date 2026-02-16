package quevedo.maximiliano.checkout.domain.exceptions;

public class CheckoutException extends RuntimeException {
    private static final long serialVersionUID = 613438989749594091L;

	public CheckoutException(String message) {
        super(message);
    }
    
    public CheckoutException(String message, Throwable cause) {
        super(message, cause);
    }
}
