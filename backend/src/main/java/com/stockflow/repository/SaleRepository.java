package com.stockflow.repository;

import com.stockflow.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SaleRepository
        extends JpaRepository<Sale, Long> {

    List<Sale> findByStoreIdOrderByCreatedAtDesc(
        Long storeId
    );
}
