package com.example.shop.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("WATCH")
public class Watch extends Product {
    private String brand;

    public Watch() {}

    public Watch(String id, String name, double price, String brand) {
        super(id, name, price);
        this.brand = brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String getDetails() {
        return "Brand of the watch: " + brand;
    }
}
