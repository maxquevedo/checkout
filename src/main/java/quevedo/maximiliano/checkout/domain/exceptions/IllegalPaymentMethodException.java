package quevedo.maximiliano.checkout.domain.exceptions;

public class IllegalPaymentMethodException extends RuntimeException{
	
	private static final long serialVersionUID = 461792239061754750L;

	public IllegalPaymentMethodException(String message) {
		super(message);
	}
	
	public IllegalPaymentMethodException(String message, Throwable cause) {
		super(message, cause);
	}
}
