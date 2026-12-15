package com.stockflow.repository;

import com.stockflow.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository
        extends JpaRepository<Store, Long> {
}
