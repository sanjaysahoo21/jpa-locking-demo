package com.example.jpalocking.service;

import com.example.jpalocking.dto.OrderRequest;
import com.example.jpalocking.dto.OrderResponse;
import com.example.jpalocking.entity.Product;
import com.example.jpalocking.exception.ProductNotFoundException;
import com.example.jpalocking.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final StatsService statsService;

    public OrderService(ProductRepository productRepository, StatsService statsService) {
        this.productRepository = productRepository;
        this.statsService = statsService;
    }

    @Transactional
    public OrderResponse createOrderPessimistic(OrderRequest request) {
        Product product = productRepository.findByIdWithPessimisticLock(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(request.getProductId()));

        if (product.getStock() < request.getQuantity()) {
            statsService.incrementFailedOutOfStock();
            throw new IllegalArgumentException("Not enough stock available");
        }

        product.setStock(product.getStock() - request.getQuantity());
        productRepository.save(product);
        statsService.incrementSuccessfulPessimistic();

        return new OrderResponse(UUID.randomUUID().toString(), product.getId(), request.getQuantity(), product.getStock());
    }

    @Transactional
    public OrderResponse createOrderOptimistic(OrderRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(request.getProductId()));

        if (product.getStock() < request.getQuantity()) {
            statsService.incrementFailedOutOfStock();
            throw new IllegalArgumentException("Not enough stock available");
        }

        product.setStock(product.getStock() - request.getQuantity());
        productRepository.save(product);
        statsService.incrementSuccessfulOptimistic();

        return new OrderResponse(UUID.randomUUID().toString(), product.getId(), request.getQuantity(), product.getStock());
    }
}

