package quevedo.maximiliano.checkout.domain;

import java.math.BigDecimal;

public interface DiscountStrategy {
    /**
     * Calculate discount amount for a given subtotal
     * @param subtotal the subtotal before discounts
     * @return the discount amount to be applied
     */
    BigDecimal calculateDiscount(BigDecimal subtotal);
    
    /**
     * Get the description of this discount
     * @return discount description
     */
    String getDescription();
    
    /**
     * Check if this discount is applicable
     * @return true if discount can be applied
     */
    boolean isApplicable();
}
