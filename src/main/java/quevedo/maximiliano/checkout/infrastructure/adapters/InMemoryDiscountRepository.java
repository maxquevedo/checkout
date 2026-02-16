package quevedo.maximiliano.checkout.infrastructure.adapters;

import org.springframework.stereotype.Repository;
import quevedo.maximiliano.checkout.application.ports.outbound.DiscountRepository;
import quevedo.maximiliano.checkout.domain.DiscountPaymentMethod;
import quevedo.maximiliano.checkout.domain.DiscountPromo;
import quevedo.maximiliano.checkout.domain.DiscountStrategy;

import java.math.BigDecimal;
import java.util.*;

@Repository
public class InMemoryDiscountRepository implements DiscountRepository {
    
    private final Map<String, DiscountStrategy> paymentMethodDiscounts = new HashMap<>();
    private final Map<String, DiscountStrategy> promoCodeDiscounts = new HashMap<>();
    
    public InMemoryDiscountRepository() {
       InitializePaymentMethodDiscounts();
       InitializePromoCodeDiscounts();
    }
    
    @Override
    public DiscountStrategy findByPaymentMethod(String paymentMethod) {
        return paymentMethodDiscounts.get(paymentMethod);
    }
    
    @Override
    public DiscountStrategy findByPromoCode(String promoCode) {
        return promoCodeDiscounts.get(promoCode);
    }
    
    @Override
    public List<DiscountStrategy> findAllActivePromos() {
        return new ArrayList<>(promoCodeDiscounts.values());
    }
    
    private void InitializePaymentMethodDiscounts() {
		paymentMethodDiscounts.put("DEBIT", new DiscountPaymentMethod("DEBIT", new BigDecimal("5"), "5% off for debit card payments"));
		paymentMethodDiscounts.put("CREDIT", new DiscountPaymentMethod("CREDIT", new BigDecimal("2"), "2% off for credit card payments"));
	}
    
    private void InitializePromoCodeDiscounts() {
    	promoCodeDiscounts.put("SUMMER2026", new DiscountPromo("SUMMER2026", new BigDecimal("10"), "10% off summer promotion"));
    	promoCodeDiscounts.put("WELCOME10", new DiscountPromo("WELCOME10", new BigDecimal("10"), "10% off welcome promotion"));
    	promoCodeDiscounts.put("FIXED50", new DiscountPromo("FIXED50", "Fixed $50000 off", new BigDecimal("50000")));
    }
    
}
