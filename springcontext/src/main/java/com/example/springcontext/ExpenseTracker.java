package com.example.springcontext;

import org.springframework.beans.factory.annotation.Qualifier;

public class ExpenseTracker {
    private PaymentService paymentService;
    private NotificationService notificationService;
    public ExpenseTracker(@Qualifier("creditcardservice") PaymentService paymentService, @Qualifier("email")NotificationService notificationService) {
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }
    public ExpenseTracker() {
    }

    public PaymentService getPaymentService() {
        return paymentService;
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void payRent(double amount) {
        paymentService.pay(amount);
        notificationService.notification("Paid rent of Rs." + amount);

    }
    public void payElectricityBill(double amount) {
        paymentService.pay(amount);
        notificationService.notification("Paid electricity bill of Rs." + amount);
    }
    public void rechargeMobile(double amount) {
        paymentService.pay(amount);
        notificationService.notification("Recharged mobile with Rs." + amount);
    }

    public void setNotificationService(Email notificationService) {
        this.notificationService = notificationService;
    }
}
