package quevedo.maximiliano.checkout.application.ports.outbound;

import quevedo.maximiliano.checkout.domain.entities.Product;
import java.util.Optional;

/**
 * Outbound Port (Hexagonal Architecture) for Product Repository
 * This interface is in the application layer and will be implemented in infrastructure
 */
public interface ProductRepository {
    
    /**
     * Find a product by its ID
     * @param id the product ID
     * @return Optional containing the product if found
     */
    Optional<Product> findById(String id);
    
    /**
     * Save or update a product
     * @param product the product to save
     * @return the saved product
     */
    Product save(Product product);
}
