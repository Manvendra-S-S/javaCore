package com.pg.sports.reward.designPattern.structural;

//Adapter Design Pattern Example: Integrating PayPalSDK into existing PaymentMethod structure

////Abstraction
//interface PaymentMethod {
// void pay(double amount);
//}
//
////Existing implementations (Low-level modules)
//class UPI implements PaymentMethod {
// public void pay(double amount) {
//     System.out.println("Paid ₹" + amount + " via UPI.");
// }
//}
//
//class CardPayment implements PaymentMethod {
// public void pay(double amount) {
//     System.out.println("Paid ₹" + amount + " using Credit Card.");
// }
//}

//Third-party class with incompatible method
class PayPalSDK {
 public void makePayment(double money) {
     System.out.println("Paid ₹" + money + " via PayPal.");
 }
}

//Adapter class that bridges PayPalSDK with PaymentMethod interface
class PayPalAdapter implements PaymentMethod {
 private PayPalSDK paypal = new PayPalSDK();

 public void pay(double amount) { //we have done jugaad here , just like adapter , we are calling another methods internally 
     paypal.makePayment(amount); // Adapts method call
 }
}

//High-level module
class Checkout {
 private final PaymentMethod payment;

 public Checkout(PaymentMethod payment) {
     this.payment = payment;
 }

 public void processOrder(double amount) {
     payment.pay(amount);
 }
}

//Client
public class StrategyPatternToAdapterPatternDemo {
 public static void main(String[] args) {
     PaymentMethod method1 = new UPI();
     PaymentMethod method2 = new CardPayment();
     PaymentMethod method3 = new PayPalAdapter(); // Using adapter

     Checkout checkout1 = new Checkout(method1);
     Checkout checkout2 = new Checkout(method2);
     Checkout checkout3 = new Checkout(method3);

     checkout1.processOrder(199.0);
     checkout2.processOrder(399.0);
     checkout3.processOrder(599.0); // PayPal via adapter
 }
}
