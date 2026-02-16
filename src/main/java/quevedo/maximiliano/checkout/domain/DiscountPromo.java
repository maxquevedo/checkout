package quevedo.maximiliano.checkout.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountPromo implements DiscountStrategy {
    private final String promoCode;
    private final BigDecimal discountPercentage;
    private final BigDecimal fixedAmount;
    private final String description;
    private final boolean active;
    
    public DiscountPromo(String promoCode, BigDecimal discountPercentage, String description) {
        this.promoCode = promoCode;
        this.discountPercentage = discountPercentage;
        this.fixedAmount = null;
        this.description = description;
        this.active = true;
    }
    
    public DiscountPromo(String promoCode, String description, BigDecimal fixedAmount) {
        this.promoCode = promoCode;
        this.discountPercentage = null;
        this.fixedAmount = fixedAmount;
        this.description = description;
        this.active = true;
    }
    
    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        if (!isApplicable() || isNullOrZero(subtotal)) {
            return BigDecimal.ZERO;
        }
        if (fixedAmount != null) {
            return fixedAmount.min(subtotal);
        }
        if (discountPercentage != null) {
            return subtotal.multiply(discountPercentage).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public String getDescription() {
        return description;
    }
    
    @Override
    public boolean isApplicable() {
        return active && (discountPercentage != null || fixedAmount != null);
    }
    
    public String getPromoCode() {
        return promoCode;
    }
    
    private boolean isNullOrZero(BigDecimal value) {
    	return value == null || BigDecimal.ZERO.equals(value);
    }
}
