package com.pg.sports.reward.multitherading.deadlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class D {
	private static Lock l1 =  new ReentrantLock();
	private static Lock l2 =  new ReentrantLock();	
	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(() -> {
			if (l1.tryLock()) {
				System.out.println(Thread.currentThread().getName()+" :: lock1 locked");
				if (l2.tryLock()) {
						System.out.println(Thread.currentThread().getName()+" :: lock2 locked");
						l2.unlock();
				}
				l1.unlock();
			}	
		});
			Thread t2 = new Thread(() -> {
				if (l2.tryLock()) {
					System.out.println(Thread.currentThread().getName()+" :: lock2 locked");
					if (l1.tryLock()) {
							System.out.println(Thread.currentThread().getName()+" :: lock1 locked");l1.unlock();
					}l2.unlock();
				}	
		});
			t1.start();
			t2.start();
	}
}
