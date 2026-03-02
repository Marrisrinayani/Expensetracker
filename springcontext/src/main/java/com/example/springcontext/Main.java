package com.example.springcontext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
//        Object obj= context.getBean("helloService");
//        HelloService service=(HelloService)obj;
//        service.sayHello();
//        ExpenseTracker tracker = (ExpenseTracker) context.getBean("expenseTracker");
//
//        tracker.payRent(10000);
//        tracker.payElectricityBill(2500);
//        tracker.rechargeMobile(499);
        ApplicationContext context =
                new ClassPathXmlApplicationContext("ApplicationContext.xml");

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Payment Method:");
        System.out.println("1. UPI");
        System.out.println("2. Debit Card");
        System.out.println("3. Credit Card");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        PaymentService paymentService = null;

        switch (choice) {
            case 1:
                paymentService = (PaymentService) context.getBean("upiPaymentService");
                break;

            case 2:
                paymentService = (PaymentService) context.getBean("debitcardService");
                break;
            case 3:
                paymentService = (PaymentService) context.getBean("creditcardservice");
                break;

            default:
                System.out.println("Invalid choice");
                System.exit(0);
        }

        // Get ExpenseTracker bean
        ExpenseTracker tracker = (ExpenseTracker) context.getBean("expenseTracker");

        // Runtime setter injection
        tracker.setPaymentService(paymentService);

        // Payments
        tracker.payRent(10000);
        tracker.payElectricityBill(2500);
        tracker.rechargeMobile(499);
    }
}
