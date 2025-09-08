package com.pg.sports.reward.multitherading.FuturesAndCompletable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//Java 21
public class _ImpVirtualThreads {
	public static void main(String[] args) {
    // Create an ExecutorService using virtual threads
//    ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

    Runnable task = () -> {
        System.out.println("Running in virtual thread: " + Thread.currentThread());
        try {
            Thread.sleep(1000); // Simulating I/O
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
//    };

    // Submit multiple tasks (lightweight!)
    for (int i = 0; i < 1000; i++) {
//        executor.submit(task);
    }

//    executor.close(); // Proper shutdown

    };
   }
}