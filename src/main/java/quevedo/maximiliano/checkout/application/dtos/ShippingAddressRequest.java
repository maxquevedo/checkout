package quevedo.maximiliano.checkout.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dirección de envío del pedido")
public record ShippingAddressRequest(
    @Schema(description = "Calle y número", example = "Av. Siempre Viva 742", requiredMode = Schema.RequiredMode.REQUIRED)
    String street, 
    
    @Schema(description = "Ciudad", example = "Springfield", requiredMode = Schema.RequiredMode.REQUIRED)
    String city, 
    
    @Schema(description = "Código de zona o región", example = "ZONE-A", requiredMode = Schema.RequiredMode.REQUIRED)
    String zoneId) {
    public ShippingAddressRequest {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street cannot be null or empty");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        if (zoneId == null || zoneId.isBlank()) {
            throw new IllegalArgumentException("ZoneId cannot be null or empty");
        }
    }
}
