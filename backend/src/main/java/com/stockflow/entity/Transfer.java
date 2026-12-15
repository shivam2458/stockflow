package com.stockflow.entity;

import com.stockflow.enums.TransferStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "transfers")
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "source_store_id", nullable = false)
    private Store sourceStore;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "target_store_id", nullable = false)
    private Store targetStore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransferStatus status = TransferStatus.COMPLETED;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @OneToMany(mappedBy = "transfer", cascade = CascadeType.PERSIST)
    private List<TransferItem> items = new ArrayList<>();

    protected Transfer() {
    }

    public Transfer(Store sourceStore, Store targetStore,
                    User createdBy) {
        this.sourceStore = sourceStore;
        this.targetStore = targetStore;
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public Store getSourceStore() {
        return sourceStore;
    }

    public Store getTargetStore() {
        return targetStore;
    }

    public TransferStatus getStatus() {
        return status;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public List<TransferItem> getItems() {
        return List.copyOf(items);
    }

    public void addItem(Product product, int quantity) {
        items.add(new TransferItem(this, product, quantity));
    }
}
