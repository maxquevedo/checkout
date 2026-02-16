package quevedo.maximiliano.checkout.domain.entities;

public record CartItem(String id, Integer quantity) {

	public CartItem{
		if(quantity <= 0){
			throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
		}

		if(id == null || id.isBlank()){
			throw new IllegalArgumentException("El sku del producto no debe ser nulo o vacío");
		}
	}

}
