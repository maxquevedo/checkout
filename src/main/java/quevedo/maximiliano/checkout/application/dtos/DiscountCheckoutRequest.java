package quevedo.maximiliano.checkout.application.dtos;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Solicitud para procesar un checkout con descuentos aplicados")
public record DiscountCheckoutRequest(
    @Schema(description = "Identificador único del carrito de compra", example = "CART-12345", requiredMode = Schema.RequiredMode.REQUIRED)
    String cartId,
    
    @Schema(description = "Lista de items en el carrito", requiredMode = Schema.RequiredMode.REQUIRED)
    List<CartItemRequest> items,
    
    @Schema(description = "Dirección de envío del pedido", requiredMode = Schema.RequiredMode.REQUIRED)
    ShippingAddressRequest shippingAddress,
    
    @Schema(description = "Método de pago seleccionado", example = "CREDIT", requiredMode = Schema.RequiredMode.REQUIRED, allowableValues = {"CREDIT", "DEBIT", "CASH"})
    String paymentMethod,
    
    @Schema(description = "Código promocional para aplicar descuentos adicionales", example = "SUMMER2026", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    String promoCode
) {    
      
    public DiscountCheckoutRequest {
        if (cartId == null || cartId.isBlank()) {
            throw new IllegalArgumentException("CartId cannot be null or empty");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Items cannot be null or empty");
        }
        if (shippingAddress == null) {
            throw new IllegalArgumentException("Shipping address cannot be null");
        }
        if (paymentMethod == null || paymentMethod.isBlank()) {
            throw new IllegalArgumentException("Payment method cannot be null or empty");
        }
    }
}
