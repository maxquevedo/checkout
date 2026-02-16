package quevedo.maximiliano.checkout.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountPaymentMethod implements DiscountStrategy {
    
    private final String paymentMethodType;
    private final BigDecimal discountPercentage;
    private final String description;
    private final boolean active;
    
    public DiscountPaymentMethod(String paymentMethodType, BigDecimal discountPercentage, String description) {
        this.paymentMethodType = paymentMethodType;
        this.discountPercentage = discountPercentage;
        this.description = description;
        this.active = true;
    }
    
    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
    	
        if (!isApplicable() || isNullOrZero(subtotal)){
            return BigDecimal.ZERO;
        }
        
        return subtotal.multiply(discountPercentage)
    			.divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }
    
    @Override
    public String getDescription() {
        return description;
    }
    
    @Override
    public boolean isApplicable() {
        return active && !isNullOrZero(discountPercentage);
    }
    
    public String getPaymentMethodType() {
        return paymentMethodType;
    }
    
    private boolean isNullOrZero(BigDecimal value) {
		return value == null || BigDecimal.ZERO.equals(value);
    }
}
