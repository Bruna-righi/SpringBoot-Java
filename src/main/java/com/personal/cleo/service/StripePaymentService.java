package com.personal.cleo.service;

import org.springframework.stereotype.Service;

@Service
public class StripePaymentService implements PaymentService {
    @Override
    public void processPayment(Double amount) {
        System.out.println("Processing STRIPE Payment");
        System.out.println("Amount : " + amount);
    }
}
