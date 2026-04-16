package com.yurii.pavlenko.payment;

/**
 * Abstract blueprint for all types of payments in the store.
 */
public abstract class Payment {

    /**
     * Abstract method representing the payment processing step.
     */
    public abstract void process();
}