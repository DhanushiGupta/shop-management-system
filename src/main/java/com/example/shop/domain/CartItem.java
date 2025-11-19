package com.example.shop.domain;

import jakarta.persistence.*;

@Entity
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "cart_id")   // foreign key column
    private Cart cart;
    @ManyToOne
    private Product product;
    private int quantity;

    private CartItem() {}

    public CartItem(Cart cart, Product product, int quantity) {
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
    }

    public double getItemTotal() {
        return product.getPrice()*quantity;
    }
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
