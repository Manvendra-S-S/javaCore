package com.pg.sports.reward.multitherading.FuturesAndCompletable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
//Using submit() + Future.get() is the cleanest way to capture exceptions inside thread pools.
//✅ Other threads are unaffected by one thread’s failure.
//✅ Allows logging and controlled handling of task-level failures in multi-threaded environments.


public class _ImpHandlingExceptionInPool {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                if (taskId == 5) {
                    throw new RuntimeException("Task " + taskId + " failed");
                }
                System.out.println("Task " + taskId + " completed by " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
        
        ExecutorService executorCaptureLogException = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 10; i++) {
            final int taskId = i;
            Future<?> future = executorCaptureLogException.submit(() -> {
                if (taskId == 5) {
                    throw new RuntimeException("Task " + taskId + " failed");
                }
                System.out.println("Task " + taskId + " completed by " + Thread.currentThread().getName());
            });

            try {
                // Will rethrow exception from the task if any
                future.get();
            } catch (ExecutionException e) {
                System.out.println("Exception in task " + taskId + ": " + e.getCause());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        executorCaptureLogException.shutdown();
    }
}

