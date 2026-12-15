package com.stockflow.entity;

import com.stockflow.enums.MovementType;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "stock_movements")
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inventory_id", nullable = false)
    private Inventory inventory;

    @Column(nullable = false)
    private int delta;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private MovementType type;

    @Column(length = 100)
    private String reference;

    @Column(length = 255)
    private String reason;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "actor", nullable = false)
    private User actor;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected StockMovement() {
    }

    public StockMovement(Inventory inventory, int delta,
                         MovementType type, String reference,
                         String reason, User actor) {

        if (type == null) {
            throw new IllegalArgumentException(
                "Movement type is required"
            );
        }

        if (delta == 0) {
            throw new IllegalArgumentException(
                "Stock movement cannot be zero"
            );
        }

        if ((type == MovementType.SALE ||
             type == MovementType.TRANSFER_OUT) && delta > 0) {
            throw new IllegalArgumentException(
                "Outgoing stock movement must be negative"
            );
        }

        if (type == MovementType.TRANSFER_IN && delta < 0) {
            throw new IllegalArgumentException(
                "Incoming stock movement must be positive"
            );
        }

        if (type == MovementType.ADJUSTMENT &&
            (reason == null || reason.isBlank())) {
            throw new IllegalArgumentException(
                "Adjustment reason is required"
            );
        }

        this.inventory = inventory;
        this.delta = delta;
        this.type = type;
        this.reference = reference;
        this.reason = reason;
        this.actor = actor;
    }

    public Long getId() {
        return id;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getDelta() {
        return delta;
    }

    public MovementType getType() {
        return type;
    }

    public String getReference() {
        return reference;
    }

    public String getReason() {
        return reason;
    }

    public User getActor() {
        return actor;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
