package com.example.shop.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ELECTRONIC")
public class Electronic extends Product {
    private String brandName;

    protected Electronic() {} // JPA

    public Electronic(String id, String name, double price, String brandName) {
        super(id, name, price);
        this.brandName = brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    @Override
    public String getDetails() {
        return "Electronic by: " + brandName;
    }
}
