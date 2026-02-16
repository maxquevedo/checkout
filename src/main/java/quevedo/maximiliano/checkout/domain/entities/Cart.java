package quevedo.maximiliano.checkout.domain.entities;

import java.util.List;

public class Cart{
		
	private final String id;
	private final List<CartItem> items;
	private final ShippingAddress shippingAddress;
	private final PaymentMethod paymentMethod;

	public Cart(String id, List<CartItem> items, ShippingAddress shippingAddress, PaymentMethod paymentMethod) {
		super();
		this.id = id;
		this.items = items;
		this.shippingAddress = shippingAddress;
		this.paymentMethod = paymentMethod;
	}

	public String getId() {
		return id;
	}

	public List<CartItem> getItems() {
		return items;
	}

	public ShippingAddress getShippingAddress() {
		return shippingAddress;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}	
    
}
