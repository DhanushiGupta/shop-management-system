package com.example.shop;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        // entry point that tells Spring Boot to start your entire application
        SpringApplication.run(ShopApplication.class, args);
    }
}