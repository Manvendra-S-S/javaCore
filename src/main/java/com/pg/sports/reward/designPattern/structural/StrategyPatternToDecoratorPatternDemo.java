package com.pg.sports.reward.designPattern.structural;

// Decorator Design Pattern Example
// Purpose: Add extra behavior (like discount, logging) to PaymentMethod without modifying original class

// Step 1: Base interface for all payment types
interface PaymentMethod {
    void pay(double amount);
}

// Step 2: Core concrete implementation – can be UPI, Card, etc.
class UPI implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " via UPI.");
    }
}

class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card.");
    }
}

// Step 3: Base Decorator class that implements PaymentMethod and wraps another PaymentMethod
// This allows chaining multiple decorators together
abstract class PaymentDecorator implements PaymentMethod {
    protected PaymentMethod wrappee; // The object being wrapped

    public PaymentDecorator(PaymentMethod wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void pay(double amount) {
        wrappee.pay(amount); // Delegates to the wrapped object
    }
}

// Step 4: Concrete Decorator that adds discount behavior
class DiscountDecorator extends PaymentDecorator {

    public DiscountDecorator(PaymentMethod wrappee) {
        super(wrappee);
    }

    @Override
    public void pay(double amount) {
        double discountedAmount = amount * 0.9; // Apply 10% discount
        System.out.println("Applying 10% discount. New amount: ₹" + discountedAmount);
        super.pay(discountedAmount); // Call wrapped pay method with discounted value
    }
}

// Step 5: Concrete Decorator that adds logging behavior
class LoggingDecorator extends PaymentDecorator {

    public LoggingDecorator(PaymentMethod wrappee) {
        super(wrappee);
    }

    @Override
    public void pay(double amount) {
        System.out.println("[LOG] Payment started for amount ₹" + amount);
        super.pay(amount); // Call the wrapped pay() method
        System.out.println("[LOG] Payment completed.");
    }
}

// Step 6: Client code to demonstrate decorator usage
public class StrategyPatternToDecoratorPatternDemo {
    public static void main(String[] args) {

        // STEP A: Create base payment object
        PaymentMethod payment = new UPI(); // Or new CardPayment();

        // STEP B: Wrap with discount decorator
        PaymentMethod discounted = new DiscountDecorator(payment);

        // STEP C: Wrap with logging decorator
        PaymentMethod decorated = new LoggingDecorator(discounted);

        // STEP D: Execute the decorated payment
        decorated.pay(1000.0); // Output will include logging + discount + original payment
    }
    
//     Step-by-step Execution Flow:
//    1. LoggingDecorator.pay(1000.0) is called
//    → Prints: [LOG] Payment started for amount ₹1000.0
//    → Calls: DiscountDecorator.pay(1000.0)
//
// 2. DiscountDecorator.pay(1000.0)
//    → Applies discount: 1000 × 0.9 = ₹900.0
//    → Prints: Applying 10% discount. New amount: ₹900.0
//    → Calls: UPI.pay(900.0)
//
// 3. UPI.pay(900.0)
//    → Prints: Paid ₹900.0 via UPI.
//
// 4. Control returns to DiscountDecorator (no additional steps)
//
// 5. Control returns to LoggingDecorator
//    → Prints: [LOG] Payment completed.

//    LoggingDecorator logs before and after.
//    DiscountDecorator modifies the amount.
//    UPI handles actual payment.
//    Decorators wrap behavior without modifying core logic.
    
}
