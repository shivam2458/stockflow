package com.stockflow.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @OneToMany(mappedBy = "sale", cascade = CascadeType.PERSIST)
    private List<SaleItem> items = new ArrayList<>();

    protected Sale() {
    }

    public Sale(Store store, User createdBy) {
        this.store = store;
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public Store getStore() {
        return store;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public List<SaleItem> getItems() {
        return List.copyOf(items);
    }

    public void addItem(Product product, int quantity,
                        BigDecimal unitPrice) {
        SaleItem item = new SaleItem(
            this, product, quantity, unitPrice
        );

        items.add(item);
        total = total.add(item.getSubtotal());
    }
}
