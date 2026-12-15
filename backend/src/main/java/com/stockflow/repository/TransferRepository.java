package com.stockflow.repository;

import com.stockflow.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransferRepository
        extends JpaRepository<Transfer, Long> {

    List<Transfer> findBySourceStoreIdOrderByCreatedAtDesc(
        Long storeId
    );

    List<Transfer> findByTargetStoreIdOrderByCreatedAtDesc(
        Long storeId
    );
}
