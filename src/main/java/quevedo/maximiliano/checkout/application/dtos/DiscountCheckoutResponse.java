package quevedo.maximiliano.checkout.application.dtos;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta del procesamiento de checkout con descuentos aplicados")
public record DiscountCheckoutResponse(
    @Schema(description = "Identificador del carrito procesado", example = "CART-12345", requiredMode = Schema.RequiredMode.REQUIRED)
    String cartId,
    
    @Schema(description = "Subtotal antes de aplicar descuentos", example = "250000", requiredMode = Schema.RequiredMode.REQUIRED)
    BigDecimal subtotal,
    
    @Schema(description = "Lista de descuentos aplicados al carrito", requiredMode = Schema.RequiredMode.REQUIRED)
    List<DiscountDetail> discountsApplied,
    
    @Schema(description = "Monto total de descuentos aplicados", example = "35500", requiredMode = Schema.RequiredMode.REQUIRED)
    BigDecimal totalDiscount,
    
    @Schema(description = "Total final a pagar después de descuentos", example = "214500", requiredMode = Schema.RequiredMode.REQUIRED)
    BigDecimal total,
    
    @Schema(description = "Método de pago utilizado", example = "CREDIT", requiredMode = Schema.RequiredMode.REQUIRED)
    String paymentMethod,
    
    @Schema(description = "Indica si el checkout fue confirmado exitosamente", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    boolean confirmed,
    
    @Schema(description = "Mensaje informativo sobre el procesamiento", example = "Checkout procesado exitosamente con 2 descuentos aplicados", requiredMode = Schema.RequiredMode.REQUIRED)
    String message,
    
    @Schema(description = "Estado del procesamiento", example = "SUCCESS", requiredMode = Schema.RequiredMode.REQUIRED, allowableValues = {"SUCCESS", "FAILED", "PENDING"})
    String status
) {
   public DiscountCheckoutResponse {
		if (cartId == null || cartId.isEmpty()) {
			throw new IllegalArgumentException("Cart ID cannot be null or empty");
		}
		if (subtotal == null || subtotal.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Subtotal cannot be null or negative");
		}
		if (totalDiscount == null || totalDiscount.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Total discount cannot be null or negative");
		}
		if (total == null || total.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Total cannot be null or negative");
		}
		if (paymentMethod == null || paymentMethod.isEmpty()) {
			throw new IllegalArgumentException("Payment method cannot be null or empty");
		}
		if (status == null || status.isEmpty()) {
			throw new IllegalArgumentException("Status cannot be null or empty");
		}
	}
}
