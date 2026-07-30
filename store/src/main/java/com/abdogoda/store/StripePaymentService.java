package com.abdogoda.store;

public class StripePaymentService implements PaymentService {
    @Override
    public String processPayment(double amount){
        System.out.println("STRIPE PAYMENT PROCESSING...");
        System.out.println("Amount: " + amount);
        return "PAYMENT SUCCESS BY STRIPE WITH $" + Double.toString(amount);
    }
}
