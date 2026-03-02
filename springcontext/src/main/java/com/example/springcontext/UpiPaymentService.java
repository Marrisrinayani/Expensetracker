package com.example.springcontext;

public class UpiPaymentService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " made through UPI.");
    }
}
