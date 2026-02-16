package quevedo.maximiliano.checkout.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import quevedo.maximiliano.checkout.application.dtos.DiscountDetail;
import quevedo.maximiliano.checkout.domain.entities.CheckoutItem;
import quevedo.maximiliano.checkout.domain.entities.PaymentMethod;
import quevedo.maximiliano.checkout.domain.entities.ShippingAddress;

public class DiscountCheckout {
    
    private final String cartId;
    private final List<CheckoutItem> items;
    private final ShippingAddress shippingAddress;
    private final PaymentMethod paymentMethod;
    private final String promoCode;
    
    private BigDecimal subtotal;
    private BigDecimal totalDiscount;
    private BigDecimal total;
    private List<DiscountDetail> discountsApplied;
    private boolean confirmed;
    private String status;
    private String message;

    public DiscountCheckout(String cartId, List<CheckoutItem> items, 
                           ShippingAddress shippingAddress, PaymentMethod paymentMethod, 
                           String promoCode) {
        if (cartId == null || cartId.isBlank()) {
            throw new IllegalArgumentException("Cart ID cannot be null or empty");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Items cannot be null or empty");
        }
        if (paymentMethod == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }
        
        this.cartId = cartId;
        this.items = new ArrayList<>(items);
        this.shippingAddress = shippingAddress;
        this.paymentMethod = paymentMethod;
        this.promoCode = promoCode;
        this.discountsApplied = new ArrayList<>();
        this.confirmed = false;
        this.status = "PENDING";
        this.message = "";
        
        this.subtotal = calculateSubtotal();
        this.totalDiscount = BigDecimal.ZERO;
        this.total = this.subtotal;
    }
    
    private BigDecimal calculateSubtotal() {
        return items.stream()
                .map(CheckoutItem::calculateItemTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(0, RoundingMode.HALF_UP);
    }
    
    public void applyDiscounts(List<DiscountStrategy> discountStrategies) {
        if (discountStrategies == null || discountStrategies.isEmpty()) {
            return;
        }
        this.discountsApplied.clear();
        BigDecimal totalDiscountAmount = BigDecimal.ZERO;
        
        for (DiscountStrategy strategy : discountStrategies) {
            if (strategy != null && strategy.isApplicable()) {
                BigDecimal discountAmount = strategy.calculateDiscount(this.subtotal);
                if (discountAmount.compareTo(BigDecimal.ZERO) > 0) {
                    this.discountsApplied.add(new DiscountDetail(
                        strategy.getDescription(), 
                        discountAmount.setScale(0, RoundingMode.HALF_UP)
                    ));
                    totalDiscountAmount = totalDiscountAmount.add(discountAmount);
                }
            }
        }
        
        this.totalDiscount = totalDiscountAmount.setScale(0, RoundingMode.HALF_UP);
        this.total = this.subtotal.subtract(this.totalDiscount);
        
        if (this.total.compareTo(BigDecimal.ZERO) < 0) {
            this.total = BigDecimal.ZERO;
        }
    }
    
    public void confirm() {
        this.confirmed = true;
        this.status = "SUCCESS";
        this.message = "Checkout processed successfully";
    }
    
    public void fail(String errorMessage) {
        this.confirmed = false;
        this.status = "FAILED";
        this.message = errorMessage;
    }
    
    public String getCartId() {
        return cartId;
    }
    
    public List<CheckoutItem> getItems() {
        return Collections.unmodifiableList(items);
    }
    
    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }
    
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
    
    public String getPromoCode() {
        return promoCode;
    }
    
    public BigDecimal getSubtotal() {
        return subtotal;
    }
    
    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }
    
    public BigDecimal getTotal() {
        return total;
    }
    
    public List<DiscountDetail> getDiscountsApplied() {
        return Collections.unmodifiableList(discountsApplied);
    }
    
    public boolean isConfirmed() {
        return confirmed;
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getMessage() {
        return message;
    }
    
}
