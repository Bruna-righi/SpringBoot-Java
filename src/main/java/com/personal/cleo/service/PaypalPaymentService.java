package com.personal.cleo.service;

import org.springframework.stereotype.Service;

@Service
public class PaypalPaymentService implements PaymentService {

    @Override
    public void processPayment(Double amount) {
        System.out.println("Processing PAYPAL Payment");
        System.out.println("Amount : " + amount);
    }
}
