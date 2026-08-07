package com.example.jpalocking.controller;

import com.example.jpalocking.dto.OrderRequest;
import com.example.jpalocking.dto.OrderResponse;
import com.example.jpalocking.dto.OrderStatsResponse;
import com.example.jpalocking.entity.Product;
import com.example.jpalocking.repository.ProductRepository;
import com.example.jpalocking.service.OrderService;
import com.example.jpalocking.service.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderService orderService;
    private final StatsService statsService;
    private final ProductRepository productRepository;

    public OrderController(OrderService orderService, StatsService statsService, ProductRepository productRepository) {
        this.orderService = orderService;
        this.statsService = statsService;
        this.productRepository = productRepository;
    }

    @PostMapping("/products/reset")
    public ResponseEntity<Map<String, String>> resetProducts() {
        orderService.resetSystem();
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "System has been reset to initial state.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @PostMapping("/orders/pessimistic")
    public ResponseEntity<OrderResponse> createOrderPessimistic(@RequestBody OrderRequest request) {
        OrderResponse response = orderService.createOrderPessimistic(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/orders/optimistic")
    public ResponseEntity<OrderResponse> createOrderOptimistic(@RequestBody OrderRequest request) {
        OrderResponse response = orderService.createOrderOptimistic(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/orders/stats")
    public ResponseEntity<OrderStatsResponse> getStats() {
        return ResponseEntity.ok(statsService.getStats());
    }
}
