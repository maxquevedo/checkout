package quevedo.maximiliano.checkout.application.services;

import org.springframework.stereotype.Service;

import quevedo.maximiliano.checkout.application.dtos.DiscountCheckoutRequest;
import quevedo.maximiliano.checkout.application.dtos.DiscountCheckoutResponse;
import quevedo.maximiliano.checkout.application.dtos.DiscountDetail;
import quevedo.maximiliano.checkout.application.dtos.CartItemRequest;
import quevedo.maximiliano.checkout.application.dtos.ShippingAddressRequest;
import quevedo.maximiliano.checkout.application.ports.outbound.DiscountRepository;
import quevedo.maximiliano.checkout.application.ports.outbound.ProductRepository;
import quevedo.maximiliano.checkout.domain.DiscountCheckout;
import quevedo.maximiliano.checkout.domain.DiscountStrategy;
import quevedo.maximiliano.checkout.domain.entities.CheckoutItem;
import quevedo.maximiliano.checkout.domain.entities.PaymentMethod;
import quevedo.maximiliano.checkout.domain.entities.Product;
import quevedo.maximiliano.checkout.domain.entities.ShippingAddress;
import quevedo.maximiliano.checkout.domain.exceptions.CheckoutException;
import quevedo.maximiliano.checkout.domain.exceptions.IllegalPaymentMethodException;
import quevedo.maximiliano.checkout.domain.exceptions.ProductNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
public class DiscountCheckoutServiceImpl implements DiscountCheckoutService {
    
    private final ProductRepository productRepository;
    private final DiscountRepository discountRepository;

    public DiscountCheckoutServiceImpl(ProductRepository productRepository, DiscountRepository discountRepository) {
        this.productRepository = productRepository;
        this.discountRepository = discountRepository;
    }

    @Override
    public DiscountCheckoutResponse processCheckout(DiscountCheckoutRequest request) {
        try {
            List<CheckoutItem> checkoutItems = buildCheckoutItems(request.items());
            ShippingAddress shippingAddress = buildShippingAddress(request.shippingAddress());
            PaymentMethod paymentMethod = PaymentMethod.valueOf(request.paymentMethod());
            
            if(!paymentMethod.isValid()) {
				throw new CheckoutException("Invalid payment method: " + request.paymentMethod());
			}
            
            DiscountCheckout checkout = new DiscountCheckout(
                request.cartId(),
                checkoutItems,
                shippingAddress,
                paymentMethod,
                request.promoCode()
            );
            
            // Collect applicable discounts
            List<DiscountStrategy> discountStrategies = collectDiscountStrategies(request); 
            checkout.applyDiscounts(discountStrategies);
            checkout.confirm();
            return mapToResponse(checkout);
            
        } catch (ProductNotFoundException e) {
            throw e;
        } catch (Exception e) {
        	if( e instanceof IllegalArgumentException) {
        		throw new IllegalPaymentMethodException("Invalid payment method: " + request.paymentMethod(), e);
        	}
            throw new CheckoutException("Error processing checkout: " + e.getMessage(), e);
        }
    }

    private List<CheckoutItem> buildCheckoutItems(List<CartItemRequest> itemRequests) {
        List<CheckoutItem> checkoutItems = new ArrayList<>();
        
        for (CartItemRequest itemRequest : itemRequests) {
            Product product = productRepository.findById(itemRequest.id())
                .orElseThrow(() -> new ProductNotFoundException(
                    "Product not found with ID: " + itemRequest.id()));
            
            checkoutItems.add(new CheckoutItem(product, itemRequest.quantity()));
        }
        return checkoutItems;
    }
    

    private ShippingAddress buildShippingAddress(ShippingAddressRequest addressRequest) {
        if (addressRequest == null) {
            return null;
        }
        return new ShippingAddress(
            null,
            addressRequest.street(),
            addressRequest.city(),
            addressRequest.zoneId()
        );
    }
    
    private List<DiscountStrategy> collectDiscountStrategies(DiscountCheckoutRequest request) {
        List<DiscountStrategy> strategies = new ArrayList<>();
        
        DiscountStrategy paymentDiscount = discountRepository
            .findByPaymentMethod(request.paymentMethod());
        if (paymentDiscount != null) {
            strategies.add(paymentDiscount);
        }
        
        if (request.promoCode() != null && !request.promoCode().isBlank()) {
            DiscountStrategy promoDiscount = discountRepository
                .findByPromoCode(request.promoCode());
            if (promoDiscount != null) {
                strategies.add(promoDiscount);
            }
        }   
        return strategies;
    }

    private DiscountCheckoutResponse mapToResponse(DiscountCheckout checkout) {
        List<DiscountDetail> discountDetails = checkout.getDiscountsApplied()
            .stream()
            .map(d -> new DiscountDetail(d.description(), d.amount()))
            .toList();
        
        return new DiscountCheckoutResponse(
            checkout.getCartId(),
            checkout.getSubtotal(),
            discountDetails,
            checkout.getTotalDiscount(),
            checkout.getTotal(),
            checkout.getPaymentMethod().name(),
            checkout.isConfirmed(),
            checkout.getMessage(),
            checkout.getStatus()
        );
    }
}
