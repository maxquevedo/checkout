package quevedo.maximiliano.checkout.domain.entities;

public enum PaymentMethod {
	DEBIT, CREDIT, CASH;

	public boolean isValid() {
		return this == DEBIT || this == CREDIT || this == CASH;
	}
}