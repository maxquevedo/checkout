package quevedo.maximiliano.checkout.application.services;

import quevedo.maximiliano.checkout.application.dtos.DiscountCheckoutRequest;
import quevedo.maximiliano.checkout.application.dtos.DiscountCheckoutResponse;

public interface DiscountCheckoutService {
    DiscountCheckoutResponse processCheckout(DiscountCheckoutRequest request);
}
