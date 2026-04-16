package com.yurii.pavlenko.app;

import com.yurii.pavlenko.payment.Payment;
import com.yurii.pavlenko.payment.methods.CashPayment;
import com.yurii.pavlenko.payment.methods.OnlinePayment;

/**
 * Entry point demonstrating the polymorphic array processing.
 */
public class PaymentLauncherApp {

    public static void main(String[] args) {
        // Array of base type storing specific subclass instances
        Payment[] payments = new Payment[] {
                new CashPayment(),
                new OnlinePayment()
        };

        // Standardized loop for specialized processing
        for (Payment payment : payments) {
            payment.process();
        }
    }
}