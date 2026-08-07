package com.example.jpalocking.service;

import com.example.jpalocking.dto.ProductResponse;
import com.example.jpalocking.exception.ProductNotFoundException;
import com.example.jpalocking.entity.Product;
import com.example.jpalocking.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private static final long RESET_PRODUCT_ID = 1L;
    private static final int INITIAL_STOCK = 20;

    private final ProductRepository productRepository;
    private final StatsService statsService;

    public ProductService(ProductRepository productRepository, StatsService statsService) {
        this.productRepository = productRepository;
        this.statsService = statsService;
    }

    /**
     * Returns product details as a DTO. Throws ProductNotFoundException for unknown IDs.
     */
    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return toResponse(product);
    }

    /**
     * Resets the system to its initial state:
     *  - Uses a native SQL query to set stock=20 and version=0 for product id=1.
     *  - A native query is required because @Version fields cannot be updated via
     *    JPQL, and calling setVersion(0) + save() would raise an OptimisticLockException.
     *  - Resets all in-memory stats counters.
     */
    @Transactional
    public void resetSystem() {
        // Ensure the product exists; create it if running fresh (edge-case safety)
        if (!productRepository.existsById(RESET_PRODUCT_ID)) {
            Product product = new Product(RESET_PRODUCT_ID, "Initial Product", INITIAL_STOCK);
            productRepository.save(product);
        } else {
            // Bypass Hibernate's @Version check by going straight to SQL
            productRepository.resetProductStockAndVersion(RESET_PRODUCT_ID, INITIAL_STOCK);
        }
        statsService.reset();
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getStock(),
                product.getVersion()
        );
    }
}
