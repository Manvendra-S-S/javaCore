package com.pg.sports.reward.javaeight.strem;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

public class OrderStreamPractice {

    static class Order {
        int orderId;
        String user;
        double amount;
        String status; // DELIVERED, CANCELLED, PENDING
        LocalDate date;

        public Order(int orderId, String user, double amount, String status, LocalDate date) {
            this.orderId = orderId;
            this.user = user;
            this.amount = amount;
            this.status = status;
            this.date = date;
        }

        public int getOrderId() { return orderId; }
        public String getUser() { return user; }
        public double getAmount() { return amount; }
        public String getStatus() { return status; }
        public LocalDate getDate() { return date; }

        @Override
        public String toString() {
            return orderId + " | " + user + " | " + amount + " | " + status + " | " + date;
        }
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order(101, "Alice", 250.0, "DELIVERED", LocalDate.of(2025, 7, 20)),
            new Order(102, "Bob", 450.0, "PENDING", LocalDate.of(2025, 7, 22)),
            new Order(103, "Alice", 300.0, "CANCELLED", LocalDate.of(2025, 6, 15)),
            new Order(104, "David", 700.0, "DELIVERED", LocalDate.of(2025, 6, 30)),
            new Order(105, "Bob", 450.0, "DELIVERED", LocalDate.of(2025, 5, 10)),
            new Order(106, "Charlie", 500.0, "DELIVERED", LocalDate.of(2025, 5, 5)),
            new Order(107, "Bob", 450.0, "DELIVERED", LocalDate.of(2025, 6, 1)),
            new Order(108, "Charlie", 200.0, "PENDING", LocalDate.of(2025, 7, 28))
        );

//        1. Group Orders by Status and Get Total Amount per Status
        orders.stream().collect(Collectors.groupingBy( 
        		o -> o.getStatus(),
        			Collectors.summingDouble( o -> o.getAmount()))).forEach( (o,s) -> {
        				System.out.println(o+" "+s);
        			});
        
//        2. Top 3 Users with Highest Total Order Amount
        orders.stream().collect(Collectors.groupingBy( o -> o.getUser(),Collectors.summingDouble(o->o.getAmount())))
        .entrySet().stream()
        .sorted( Map.Entry.<String,Double>comparingByValue().reversed())
        .limit(3);
//        .forEach( (u,a) -> {
//        	System.out.println(u+" "+s);
//        });
        
        
        
    }
}
