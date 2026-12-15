package com.stockflow.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "inventory",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_inventory_store_product",
        columnNames = {"store_id", "product_id"}
    )
)
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private int quantity = 0;

    @Column(name = "low_stock_threshold", nullable = false)
    private int lowStockThreshold = 10;

    @Version
    @Column(nullable = false)
    private Long version;

    protected Inventory() {
    }

    public Inventory(Store store, Product product,
                     int quantity, int lowStockThreshold) {
        this.store = store;
        this.product = product;
        setQuantity(quantity);
        setLowStockThreshold(lowStockThreshold);
    }

    public Long getId() {
        return id;
    }

    public Store getStore() {
        return store;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Inventory quantity cannot be negative"
            );
        }
        this.quantity = quantity;
    }

    public int getLowStockThreshold() {
        return lowStockThreshold;
    }

    public void setLowStockThreshold(int threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException(
                "Low stock threshold cannot be negative"
            );
        }
        this.lowStockThreshold = threshold;
    }

    public Long getVersion() {
        return version;
    }

    public boolean isLowStock() {
        return quantity <= lowStockThreshold;
    }
}
