package com.example.jpalocking.controller;

import com.example.jpalocking.dto.OrderRequest;
import com.example.jpalocking.dto.OrderResponse;
import com.example.jpalocking.dto.OrderStatsResponse;
import com.example.jpalocking.dto.ProductResponse;
import com.example.jpalocking.service.OrderService;
import com.example.jpalocking.service.ProductService;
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
    private final ProductService productService;
    private final StatsService statsService;

    public OrderController(OrderService orderService, ProductService productService, StatsService statsService) {
        this.orderService = orderService;
        this.productService = productService;
        this.statsService = statsService;
    }

    @PostMapping("/products/reset")
    public ResponseEntity<Map<String, String>> resetProducts() {
        productService.resetSystem();
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "System has been reset to initial state.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {
        ProductResponse product = productService.getProduct(id);
        return ResponseEntity.ok(product);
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
