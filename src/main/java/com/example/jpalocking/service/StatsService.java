package com.example.jpalocking.service;

import com.example.jpalocking.dto.OrderStatsResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class StatsService {
    private final AtomicLong successfulOrdersPessimistic = new AtomicLong(0);
    private final AtomicLong successfulOrdersOptimistic = new AtomicLong(0);
    private final AtomicLong failedOrdersOutOfStock = new AtomicLong(0);
    private final AtomicLong failedOrdersConflict = new AtomicLong(0);

    public void incrementSuccessfulPessimistic() {
        successfulOrdersPessimistic.incrementAndGet();
    }

    public void incrementSuccessfulOptimistic() {
        successfulOrdersOptimistic.incrementAndGet();
    }

    public void incrementFailedOutOfStock() {
        failedOrdersOutOfStock.incrementAndGet();
    }

    public void incrementFailedConflict() {
        failedOrdersConflict.incrementAndGet();
    }

    public void reset() {
        successfulOrdersPessimistic.set(0);
        successfulOrdersOptimistic.set(0);
        failedOrdersOutOfStock.set(0);
        failedOrdersConflict.set(0);
    }

    public OrderStatsResponse getStats() {
        OrderStatsResponse response = new OrderStatsResponse();
        response.setSuccessfulOrdersPessimistic(successfulOrdersPessimistic.get());
        response.setSuccessfulOrdersOptimistic(successfulOrdersOptimistic.get());
        response.setFailedOrdersOutOfStock(failedOrdersOutOfStock.get());
        response.setFailedOrdersConflict(failedOrdersConflict.get());
        response.setAverageLockWaitTimeMs(-1); // Placeholder as per requirement
        return response;
    }
}
