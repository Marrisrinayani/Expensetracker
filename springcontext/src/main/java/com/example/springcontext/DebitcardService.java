package com.example.springcontext;

public class DebitcardService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using Debit Card");
    }

}
