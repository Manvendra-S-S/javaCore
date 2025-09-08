package com.pg.sports.reward.multitherading.volatileUse;

class Counter {
    volatile int count = 0;
}
//Issue:
//Even though count is volatile, count++ is not atomic, so race conditions can occur.
//Solution: Use AtomicInteger or synchronization.
public class Q2VolatileCounterVsAtomicCouner {
    public static void main(String[] args) {
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.count++; // Not atomic, may cause issues
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Final Counter Value: " + counter.count);
    }
}
