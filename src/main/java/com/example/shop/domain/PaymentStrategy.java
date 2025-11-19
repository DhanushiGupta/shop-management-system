package com.example.shop.domain;

public interface PaymentStrategy {
    boolean pay(double amount);
}
