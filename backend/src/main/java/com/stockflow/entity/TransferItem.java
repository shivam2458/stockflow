package com.stockflow.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "transfer_items",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_transfer_product",
        columnNames = {"transfer_id", "product_id"}
    )
)
public class TransferItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transfer_id", nullable = false)
    private Transfer transfer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private int quantity;

    protected TransferItem() {
    }

    public TransferItem(Transfer transfer, Product product,
                        int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Transfer quantity must be positive"
            );
        }

        this.transfer = transfer;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public Transfer getTransfer() {
        return transfer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
