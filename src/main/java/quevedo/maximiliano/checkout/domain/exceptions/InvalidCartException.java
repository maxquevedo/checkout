package quevedo.maximiliano.checkout.domain.exceptions;

public class InvalidCartException extends RuntimeException {
    private static final long serialVersionUID = -3878131413707252194L;

	public InvalidCartException(String message) {
        super(message);
    }
}
