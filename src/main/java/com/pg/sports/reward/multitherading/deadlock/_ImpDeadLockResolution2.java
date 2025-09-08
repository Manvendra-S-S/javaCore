package com.pg.sports.reward.multitherading.deadlock;

public class _ImpDeadLockResolution2 {
//	Always Lock Resources in the Same Order
//	If every thread acquires locks in the same order, deadlocks cannot occur.
//	Both threads attempt to lock resource1 first and then resource2. This avoids circular waiting.
	private final static Object object1 = new Object();
	private final static Object object2 = new Object();
	public static void main(String[] args) {
		Runnable p1 =() -> {
			synchronized (object1) {
				System.out.println(Thread.currentThread().getName()+" locked ::"+object1.toString().split("@")[1]);
				synchronized (object2) {
					System.out.println(Thread.currentThread().getName()+" locked ::"+object2.toString().split("@")[1]);
					
				}
			}
		};
		Runnable p2 =() -> {
			synchronized (object1) {
				System.out.println(Thread.currentThread().getName()+" locked ::"+object1.toString().split("@")[1]);
				synchronized (object2) {
					System.out.println(Thread.currentThread().getName()+" locked ::"+object2.toString().split("@")[1]);	
				}
			}
		};
		Thread thread1 = new Thread(p1);
		Thread thread2 = new Thread(p2);
		thread1.start();
		thread2.start();
	}
}
