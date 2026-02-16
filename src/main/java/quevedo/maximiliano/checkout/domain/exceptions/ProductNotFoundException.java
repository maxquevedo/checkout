package quevedo.maximiliano.checkout.domain.exceptions;

public class ProductNotFoundException extends RuntimeException {
    private static final long serialVersionUID = -2997046320753671944L;

	public ProductNotFoundException(String message) {
        super(message);
    }
}
