package com.example.shop.controller;

import com.example.shop.domain.Book;
import com.example.shop.domain.Electronic;
import com.example.shop.domain.Product;
import com.example.shop.domain.Watch;
import com.example.shop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductRepository productRepository;

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable String id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    @PostMapping("/book")
    public Book addBook(@RequestBody Book book) {
        return productRepository.save(book);
    }

    @PostMapping("/electronic")
    public Electronic addElectronic(@RequestBody Electronic electronic) {
        return productRepository.save(electronic);
    }

    @PostMapping("/watch")
    public Watch addWatch(@RequestBody Watch electronic) {
        return productRepository.save(electronic);
    }
}
