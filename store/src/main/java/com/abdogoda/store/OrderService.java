package com.abdogoda.store;

public class OrderService {
    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public String placeOrder(){
        return paymentService.processPayment(10);
    }
}
