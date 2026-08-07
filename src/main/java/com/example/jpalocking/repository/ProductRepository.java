package com.example.jpalocking.repository;

import com.example.jpalocking.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id = :id")
    Optional<Product> findByIdWithPessimisticLock(@Param("id") Long id);

    /**
     * Resets a product's stock and version directly via native SQL.
     * Using native SQL is required because:
     *  - JPQL cannot update a @Version-managed column
     *  - Calling entity.setVersion(0) + save() would trigger OptimisticLockException
     */
    @Modifying
    @Query(value = "UPDATE products SET stock = :stock, version = 0 WHERE id = :id", nativeQuery = true)
    void resetProductStockAndVersion(@Param("id") Long id, @Param("stock") int stock);
}
