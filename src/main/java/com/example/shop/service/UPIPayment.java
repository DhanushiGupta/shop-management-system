package com.example.shop.service;

import com.example.shop.domain.PaymentStrategy;
import org.springframework.stereotype.Component;

@Component("upiPayment")
public class UPIPayment implements PaymentStrategy {
    private String UPIid;
    public void setUPIid(String UPIid) {
        this.UPIid = UPIid;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid " + amount + " using UPI Payment");
        return true;
    }
}
