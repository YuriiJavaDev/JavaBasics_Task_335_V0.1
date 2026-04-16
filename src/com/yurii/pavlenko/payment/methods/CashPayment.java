package com.yurii.pavlenko.payment.methods;

import com.yurii.pavlenko.payment.Payment;

/**
 * Concrete implementation for physical cash transactions.
 */
public class CashPayment extends Payment {

    @Override
    public void process() {
        System.out.println("Cash Payment");
    }
}