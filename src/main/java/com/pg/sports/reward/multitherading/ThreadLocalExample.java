package com.pg.sports.reward.multitherading;

public class ThreadLocalExample {
    static ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 1);

    public static void main(String[] args) {
        Runnable task = () -> {
            System.out.println(Thread.currentThread().getName() + " initial: " + threadLocal.get());
            threadLocal.set(threadLocal.get() + 1);
            System.out.println(Thread.currentThread().getName() + " updated: " + threadLocal.get());
        };

        new Thread(task).start();
        new Thread(task).start();
    }
}
