package com.bistrobliss.service;

// You'll define methods for creating payment intents, handling callbacks, etc.
public interface PaymentService {
    // Example: Initiate a payment
    String createPaymentIntent(double amount, String currency, Long userId, Long cartId);
    // Example: Handle a successful payment callback/webhook
    boolean handlePaymentSuccess(String paymentId, String status);
}