package com.abdogoda.store;

public class PayPalPaymentService implements  PaymentService{
    @Override
    public String processPayment(double amount) {
        System.out.println("PAYPAL PAYMENT PROCESSING...");
        System.out.println("Amount: " + amount);
        return "PAYMENT SUCCESS BY PAYPAL WITH $" + Double.toString(amount);
    }
}
