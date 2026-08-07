package com.example.jpalocking.dto;

public class OrderStatsResponse {
    private long successfulOrdersPessimistic;
    private long successfulOrdersOptimistic;
    private long failedOrdersOutOfStock;
    private long failedOrdersConflict;
    private long averageLockWaitTimeMs;

    public long getSuccessfulOrdersPessimistic() {
        return successfulOrdersPessimistic;
    }

    public void setSuccessfulOrdersPessimistic(long successfulOrdersPessimistic) {
        this.successfulOrdersPessimistic = successfulOrdersPessimistic;
    }

    public long getSuccessfulOrdersOptimistic() {
        return successfulOrdersOptimistic;
    }

    public void setSuccessfulOrdersOptimistic(long successfulOrdersOptimistic) {
        this.successfulOrdersOptimistic = successfulOrdersOptimistic;
    }

    public long getFailedOrdersOutOfStock() {
        return failedOrdersOutOfStock;
    }

    public void setFailedOrdersOutOfStock(long failedOrdersOutOfStock) {
        this.failedOrdersOutOfStock = failedOrdersOutOfStock;
    }

    public long getFailedOrdersConflict() {
        return failedOrdersConflict;
    }

    public void setFailedOrdersConflict(long failedOrdersConflict) {
        this.failedOrdersConflict = failedOrdersConflict;
    }

    public long getAverageLockWaitTimeMs() {
        return averageLockWaitTimeMs;
    }

    public void setAverageLockWaitTimeMs(long averageLockWaitTimeMs) {
        this.averageLockWaitTimeMs = averageLockWaitTimeMs;
    }
}
