package com.example.shop.service;

import com.example.shop.domain.Cart;
import com.example.shop.domain.Product;
import com.example.shop.repository.CartRepository;
import com.example.shop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepo;
    @Autowired
    private ProductRepository productRepo;

    public Cart addToCart(Long cartId, String productId, int quantity) {
        Cart cart = cartRepo.findById(cartId).orElse(new Cart());
        Product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        cart.addItem(cart, product, quantity);
        return cartRepo.save(cart);
    }

    public double getTotal(Long cartId) {
        Cart cart = cartRepo.findById(cartId).orElseThrow();
        return cart.calculateTotal();
    }
}