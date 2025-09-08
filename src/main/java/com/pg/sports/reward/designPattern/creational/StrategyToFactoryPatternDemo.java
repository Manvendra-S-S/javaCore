package com.pg.sports.reward.designPattern.creational;

//Factory Design Pattern Example with Payment Methods (NO Adapter)

//Common interface
interface PaymentMethod {
 void pay(double amount);
}

//Concrete implementations
class UPI implements PaymentMethod {
 public void pay(double amount) {
     System.out.println("Paid ₹" + amount + " via UPI.");
 }
}

class CardPayment implements PaymentMethod {
 public void pay(double amount) {
     System.out.println("Paid ₹" + amount + " using Credit Card.");
 }
}

class CashOnDelivery implements PaymentMethod {
 public void pay(double amount) {
     System.out.println("Payment of ₹" + amount + " will be collected on delivery.");
 }
}

//Factory class to create PaymentMethod objects
class PaymentFactory {
 public static PaymentMethod getPaymentMethod(String type) {
     switch (type.toLowerCase()) {
         case "upi":
             return new UPI();
         case "card":
             return new CardPayment();
         case "cod":
             return new CashOnDelivery();
         default:
           return (PaymentMethod) new Exception("");
     }
 }
}

//Client
public class StrategyToFactoryPatternDemo {
 public static void main(String[] args) {
     // Simulate user input or config
     String userChoice = "card";

     // Use Factory to get the correct implementation
     PaymentMethod method = PaymentFactory.getPaymentMethod(userChoice);

     // Use the payment method
     method.pay(499.0);
 }
}
