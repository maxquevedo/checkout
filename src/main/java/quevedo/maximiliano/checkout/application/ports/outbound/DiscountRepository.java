package quevedo.maximiliano.checkout.application.ports.outbound;

import java.util.List;

import quevedo.maximiliano.checkout.domain.DiscountStrategy;

public interface DiscountRepository {
    
    /**
     * Find discount by payment method type
     * @param paymentMethod the payment method (e.g., "DEBIT", "CREDIT")
     * @return DiscountStrategy if found, null otherwise
     */
    DiscountStrategy findByPaymentMethod(String paymentMethod);
    
    /**
     * Find discount by promo code
     * @param promoCode the promotional code
     * @return DiscountStrategy if found, null otherwise
     */
    DiscountStrategy findByPromoCode(String promoCode);
    
    /**
     * Get all active promotional discounts
     * @return list of active promotional discounts
     */
    List<DiscountStrategy> findAllActivePromos();
}
