package com.example.springcontext;

public class HelloService {
    private String message;
    public HelloService(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void sayHello() {
        System.out.println("Hello, " + message + "!");
    }
}
