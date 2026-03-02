package com.example.springcontext;

public class CreditService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using Credit Card");
    }
}
