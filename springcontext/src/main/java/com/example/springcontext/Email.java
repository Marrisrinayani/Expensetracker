package com.example.springcontext;

public class Email implements NotificationService{
    @Override
    public void notification(String msg) {
        System.out.println("Email sent with message: "+msg);
    }
}
