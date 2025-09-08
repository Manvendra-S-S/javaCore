package com.pg.sports.reward.multitherading.volatileUse;

import java.util.concurrent.atomic.AtomicInteger;
//✅ Perfect Scenario for Using AtomicInteger
//Use AtomicInteger when multiple threads need to update a shared counter safely without race conditions.
//
//Scenario: Counting Requests in a Web Server
//Imagine a web server handling multiple requests concurrently. We need to track the total number of requests accurately, 
//even when multiple threads are updating the counter at the same time.
//When to Use AtomicInteger?
//✔ Counting operations (requests, messages, users, clicks, etc.)
//✔ Unique ID generation (incrementAndGet())
//✔ Thread-safe shared state updates
//
//❌ Not needed if only one thread updates the variable
//❌ Not ideal for complex updates (use synchronized or ReentrantLock)
class RequestHandler implements Runnable {
     static AtomicInteger requestCount = new AtomicInteger(0);

    @Override
    public void run() {
        int currentCount = requestCount.incrementAndGet(); // *********Most importane method Thread-safe increment
        System.out.println(Thread.currentThread().getName() + " processed request. Total: " + currentCount);
    }
}

public class Q5AtomicIntegerExample {
    public static void main(String[] args) {
        Thread[] threads = new Thread[5]; // Simulating 5 concurrent requests

        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(new RequestHandler(), "Thread-" + i);
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join(); // Wait for all threads to finish
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
     // Correctly accessing the static field
        System.out.println("Final request count: " + RequestHandler.requestCount);
    }
}

