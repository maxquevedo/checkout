package quevedo.maximiliano.checkout.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Item del carrito de compra")
public record CartItemRequest(
    @Schema(description = "Identificador único del producto", example = "p-001", requiredMode = Schema.RequiredMode.REQUIRED)
    String id, 
    
    @Schema(description = "Cantidad del producto", example = "2", requiredMode = Schema.RequiredMode.REQUIRED, minimum = "1")
    Integer quantity) {
    public CartItemRequest {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
    }
}
