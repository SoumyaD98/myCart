package com.mycart.order_inventory_service.inventory.model;

import com.mycart.order_inventory_service.product.model.Product;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "inventory", uniqueConstraints =
@UniqueConstraint(columnNames = "product_id"))
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @OneToOne(optional = false)
    @JoinColumn(name = "product_id",nullable = false)
    private Product product;

    @Min(0)
    @Column(nullable = false)
    private Integer availableQty;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotNull Product getProduct() {
        return product;
    }

    public void setProduct(@NotNull Product product) {
        this.product = product;
    }

    public @Min(0) Integer getAvailableQty() {
        return availableQty;
    }

    public void setAvailableQty(@Min(0) Integer availableQty) {
        this.availableQty = availableQty;
    }
}
