package com.example.shop.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="carts")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();
    // No constructors defined, In this case there is no
    // need of no-args constructor. Compiler adds one
    // protected Cart() {}

    public void addItem(Cart cart, Product product, int quantity) {
        items.add(new CartItem(cart, product, quantity));
    }

    public double calculateTotal() {
        return items.stream()
                .mapToDouble(CartItem::getItemTotal)
                .sum();
    }
    public List<CartItem> getItems() {
        return items;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}
