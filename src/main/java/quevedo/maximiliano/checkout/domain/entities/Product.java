package quevedo.maximiliano.checkout.domain.entities;

import java.math.BigDecimal;

public record Product(String id, String name, BigDecimal price) {
	public Product {
		if (id == null || id.isBlank()) {
			throw new IllegalArgumentException("El id del producto no debe ser nulo o blanco.");
		}
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("El nombre del producto no debe ser nulo o blanco.");
		}
		if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("El precio no debe ser nulo o negativo.");
		}
	}
}
