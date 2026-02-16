package quevedo.maximiliano.checkout.application.ports.inbound;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import quevedo.maximiliano.checkout.application.dtos.DiscountCheckoutRequest;
import quevedo.maximiliano.checkout.application.dtos.DiscountCheckoutResponse;
import quevedo.maximiliano.checkout.application.services.DiscountCheckoutService;
import quevedo.maximiliano.checkout.domain.exceptions.CheckoutException;
import quevedo.maximiliano.checkout.domain.exceptions.IllegalPaymentMethodException;
import quevedo.maximiliano.checkout.domain.exceptions.InvalidCartException;
import quevedo.maximiliano.checkout.domain.exceptions.ProductNotFoundException;

@RestController
@RequestMapping("/discountCheckout")
@Tag(name = "Discount Checkout API", description = "API para procesar descuentos de carritos de compra")
public class DiscountCheckoutController {
    
	private final DiscountCheckoutService checkoutService;
	
	public DiscountCheckoutController( @Valid DiscountCheckoutService checkoutService) {
		this.checkoutService = checkoutService;
	}
	
	@PostMapping("/process")
	@Operation(
		summary = "Procesar checkout con descuentos", 
		description = "Procesa un carrito de compra aplicando todos los descuentos disponibles según el método de pago, código promocional y estrategias de descuento configuradas. Retorna el total final con el detalle de descuentos aplicados.",
		requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
			description = "Datos del carrito y preferencias del cliente para procesar el checkout",
			required = true,
			content = @Content(
				mediaType = MediaType.APPLICATION_JSON_VALUE,
				schema = @Schema(implementation = DiscountCheckoutRequest.class),
				examples = {
					@ExampleObject(
						name = "Checkout con código promocional",
						summary = "Ejemplo completo con promo code",
						value = """
							{
							  "cartId": "CART-12345",
							  "items": [
							    {"id": "p-001", "quantity": 2},
							    {"id": "p-002", "quantity": 1}
							  ],
							  "shippingAddress": {
							    "street": "Av. Siempre Viva 742",
							    "city": "Springfield",
							    "zoneId": "ZONE-A"
							  },
							  "paymentMethod": "DEBIT",
							  "promoCode": "SUMMER2026"
							}
							"""
					),
					@ExampleObject(
						name = "Checkout sin promo code",
						summary = "Ejemplo sin código promocional",
						value = """
							{
							  "cartId": "CART-67890",
							  "items": [
							    {"id": "p-003", "quantity": 5}
							  ],
							  "shippingAddress": {
							    "street": "Calle Falsa 123",
							    "city": "Buenos Aires",
							    "zoneId": "ZONE-B"
							  },
							  "paymentMethod": "DEBIT"
							}
							"""
					)
				}
			)
		)
	)
	@ApiResponses(value = {
			@ApiResponse(
				responseCode = "200", 
				description = "Checkout procesado exitosamente con descuentos aplicados",
				content = @Content(
					mediaType = MediaType.APPLICATION_JSON_VALUE,
					schema = @Schema(implementation = DiscountCheckoutResponse.class),
					examples = @ExampleObject(
						name = "Respuesta exitosa",
						value = """
							{
							  "cartId": "CART-12345",
							  "subtotal": 250000,
							  "discountsApplied": [
							    {"description": "Descuento por método de pago", "amount": 15500},
							    {"description": "Código promocional SUMMER2026", "amount": 20000}
							  ],
							  "totalDiscount": 35500,
							  "total": 214500,
							  "paymentMethod": "CREDIT",
							  "confirmed": true,
							  "message": "Checkout procesado exitosamente con 2 descuentos aplicados",
							  "status": "SUCCESS"
							}
							"""
					)
				)
			),
			@ApiResponse(
				responseCode = "400", 
				description = "Solicitud inválida - El carrito está vacío, datos mal formados, método de pago inválido o carrito no válido",
				content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE)
			),
			@ApiResponse(
				responseCode = "404", 
				description = "Producto no encontrado - Uno o más productos del carrito no existen en el sistema",
				content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE)
			),
			@ApiResponse(
				responseCode = "500", 
				description = "Error interno del servidor durante el procesamiento del checkout",
				content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE)
			)
	})
	
	private ResponseEntity<DiscountCheckoutResponse> processCheckout(
			@RequestBody @Valid DiscountCheckoutRequest request) {
		DiscountCheckoutResponse checkoutResponse = null;
		
		try {
			checkoutResponse = checkoutService.processCheckout(request);
		}catch(Exception e) {
			switch(e) {
			case CheckoutException ce:
				return ResponseEntity.badRequest().build();
			case InvalidCartException ice:
				return ResponseEntity.badRequest().build();
			case ProductNotFoundException pnfe:
				return ResponseEntity.status(404).build();
			case IllegalPaymentMethodException ipme:
				return ResponseEntity.badRequest().build();
			case RuntimeException re:
				return ResponseEntity.status(500).build();
			default :
				return ResponseEntity.status(500).build();
			}
		}

		if(checkoutResponse != null) {
			return ResponseEntity.ok(checkoutResponse);
		}
		return ResponseEntity.status(500).build();
	}
}
