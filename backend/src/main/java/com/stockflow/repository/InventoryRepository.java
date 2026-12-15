package com.stockflow.repository;

import com.stockflow.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {

    List<Inventory> findByStoreId(Long storeId);

    List<Inventory> findByProductId(Long productId);

    Optional<Inventory> findByStoreIdAndProductId(
        Long storeId, Long productId
    );

    @Query("""
        SELECT i FROM Inventory i
        WHERE i.quantity <= i.lowStockThreshold
        """)
    List<Inventory> findLowStockItems();
}
