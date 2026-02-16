package quevedo.maximiliano.checkout.domain.entities;

import java.math.BigDecimal;

public record CheckoutItem(Product product, int quantity) {
    
    public CheckoutItem {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
    }
    
    public BigDecimal calculateItemTotal() {
        return product.price().multiply(new BigDecimal(quantity));
    }
    
    public String getProductId() {
        return product.id();
    }
    
    public String getProductName() {
        return product.name();
    }
    
    public BigDecimal getUnitPrice() {
        return product.price();
    }
}
