package com.example.shop.service;

import com.example.shop.domain.Cart;
import com.example.shop.domain.PaymentStrategy;
import com.example.shop.repository.CartRepository;
import com.example.shop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderService {
    @Autowired
    private CartRepository cartRepo;
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private Map<String, PaymentStrategy> paymentStrategies;

    public String checkout(Long cartId, String paymentType) {
        Cart cart = cartRepo.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));
        double amount = cart.calculateTotal();
        PaymentStrategy paymentStrategy = paymentStrategies.get(paymentType);
        if (paymentStrategy == null) {
            throw new RuntimeException("Invalid payment type: " + paymentType);
        }
        boolean success = paymentStrategy.pay(amount);

        return success ? "Order Completed" : "Payment Failed";
    }
}
