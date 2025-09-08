package com.pg.sports.reward.multitherading.volatileUse;

class SharedResource {
    volatile boolean flag = false; //without volatile infinite loop
}
//The volatile keyword ensures that when one thread updates flag, 
//other threads see the updated value immediately.
public class  Q1VolatileEnsuresVisibilityAcrossThreads {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        // Writer Thread
        new Thread(() -> {
            try {
                Thread.sleep(30); // Simulate some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            resource.flag = true; // Change value
            System.out.println("Writer Thread: Flag set to true");
        }).start();

        // Reader Thread
        new Thread(() -> {
            while (!resource.flag) {
                   System.out.println("waiting for value to become  ");
            }
            System.out.println("Reader Thread: Detected flag change");
        }).start();
    }
}
