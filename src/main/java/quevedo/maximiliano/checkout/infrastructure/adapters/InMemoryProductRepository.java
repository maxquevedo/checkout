package quevedo.maximiliano.checkout.infrastructure.adapters;

import org.springframework.stereotype.Repository;
import quevedo.maximiliano.checkout.application.ports.outbound.ProductRepository;
import quevedo.maximiliano.checkout.domain.entities.Product;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * In-Memory implementation of ProductRepository (Secondary Adapter - Hexagonal Architecture)
 * Infrastructure Layer
 */
@Repository
public class InMemoryProductRepository implements ProductRepository {
    
    private final Map<String, Product> products = new HashMap<>();
    
    public InMemoryProductRepository() {
        // Initialize with sample products
        products.put("p-001", new Product("p-001", "Laptop", new BigDecimal("1200000")));
        products.put("p-002", new Product("p-002", "Mouse", new BigDecimal("25000")));
        products.put("p-003", new Product("p-003", "Keyboard", new BigDecimal("7500")));
        products.put("p-004", new Product("p-004", "Monitor", new BigDecimal("350000")));
        products.put("p-005", new Product("p-005", "USB Cable", new BigDecimal("1000")));
        products.put("p-006", new Product("p-006", "Webcam", new BigDecimal("89000")));
        products.put("p-007", new Product("p-007", "Headphones", new BigDecimal("12000")));
        products.put("p-008", new Product("p-008", "SSD 500GB", new BigDecimal("45000")));
        products.put("p-009", new Product("p-009", "RAM 16GB", new BigDecimal("95000")));
        products.put("p-010", new Product("p-010", "Graphics Card", new BigDecimal("450000")));
    }
    
    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }
    
    @Override
    public Product save(Product product) {
        products.put(product.id(), product);
        return product;
    }
}
