package com.example.shop.controller;

import com.example.shop.domain.Cart;
import com.example.shop.domain.Product;
import com.example.shop.repository.CartRepository;
import com.example.shop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    CartRepository cartRepository;

    @Autowired
    ProductRepository productRepository;

    @PostMapping("/create")
    public Cart createCart() {
        return cartRepository.save(new Cart());
    }

    @PostMapping("/{cartId}/add")
    public Cart addItemsToCart(@PathVariable Long cartId, @RequestParam String productId, @RequestParam int quantity) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        cart.addItem(cart, product, quantity);
        return cartRepository.save(cart);
    }

    @GetMapping("/{cartId}")
    public Cart viewCart(@PathVariable Long cartId) {
        return cartRepository.findById(cartId).orElseThrow(()->new RuntimeException("Cart not found"));
    }
}
