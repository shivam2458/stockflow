package com.stockflow;

import com.stockflow.entity.Inventory;
import com.stockflow.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class PersistenceTests {

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private TransferRepository transferRepository;

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Test
    void allRepositoriesCanAccessDatabase() {
        assertTrue(storeRepository.count() >= 0);
        assertTrue(categoryRepository.count() >= 0);
        assertTrue(productRepository.count() >= 0);
        assertTrue(inventoryRepository.count() >= 0);
        assertTrue(userRepository.count() >= 0);
        assertTrue(saleRepository.count() >= 0);
        assertTrue(transferRepository.count() >= 0);
        assertTrue(stockMovementRepository.count() >= 0);
    }

    @Test
    void unknownProductSkuReturnsEmpty() {
        assertTrue(
            productRepository
                .findBySku("NONEXISTENT-TEST-SKU")
                .isEmpty()
        );
    }

    @Test
    void unknownUserEmailReturnsEmpty() {
        assertTrue(
            userRepository
                .findByEmail("nonexistent-test@example.invalid")
                .isEmpty()
        );
    }

    @Test
    void unknownStoreReturnsNoInventory() {
        assertTrue(
            inventoryRepository.findByStoreId(-1L).isEmpty()
        );
    }

    @Test
    void lowStockQueryReturnsOnlyLowStockItems() {
        List<Inventory> items =
            inventoryRepository.findLowStockItems();

        assertTrue(
            items.stream().allMatch(Inventory::isLowStock)
        );
    }

    @Test
    void inventoryRelationshipsCanBeLoaded() {
        for (Inventory item : inventoryRepository.findAll()) {
            assertNotNull(item.getStore());
            assertNotNull(item.getProduct());
            assertNotNull(item.getStore().getId());
            assertNotNull(item.getProduct().getId());
        }
    }
}
