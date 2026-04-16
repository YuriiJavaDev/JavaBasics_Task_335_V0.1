package com.yurii.pavlenko.payment.methods;

import com.yurii.pavlenko.payment.Payment;

/**
 * Concrete implementation for digital online transactions.
 */
public class OnlinePayment extends Payment {

    @Override
    public void process() {
        System.out.println("Online Payment");
    }
}