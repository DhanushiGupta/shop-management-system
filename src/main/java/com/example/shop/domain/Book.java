package com.example.shop.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("BOOK")
public class Book extends Product {
    private String author;

    protected Book() {} // JPA

    public Book(String id, String name, double price, String author) {
        super(id, name, price);
        this.author = author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String getDetails() {
        return "Book by: " + author;
    }
}
