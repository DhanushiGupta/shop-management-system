package com.example.shop.domain;

import java.util.List;

public class Order {
    private List<CartItem> items;
    private double totalAmount;
    private String status;

    public Order(List<CartItem> items) {
        this.items = items;
        this.totalAmount = calculateTotal();
        this.status = "CREATED";
    }
    private double calculateTotal() {
        return items.stream()
                .mapToDouble(CartItem::getItemTotal)
                .sum();
    }

    public boolean processOrder(PaymentStrategy payment) {
        if(payment.pay(totalAmount)) {
            status = "PAID";
            System.out.println("Order paid and completed");
            return true;
        }
        status = "FAILED";
        return false;
    }
}
