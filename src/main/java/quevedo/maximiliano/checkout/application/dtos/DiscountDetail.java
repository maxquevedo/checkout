package quevedo.maximiliano.checkout.application.dtos;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Detalle de un descuento aplicado")
public record DiscountDetail(
    @Schema(description = "Descripción del descuento aplicado", example = "Descuento por método de pago", requiredMode = Schema.RequiredMode.REQUIRED)
    String description, 
    
    @Schema(description = "Monto del descuento", example = "15.50", requiredMode = Schema.RequiredMode.REQUIRED, minimum = "0")
    BigDecimal amount) {
	public DiscountDetail {
		if (description == null || description.isBlank()) {
			throw new IllegalArgumentException("Description cannot be null or blank");
		}
		if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Amount cannot be null or negative");
		}
	}
}