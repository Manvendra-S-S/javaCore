package com.pg.sports.reward.multitherading;

import java.awt.desktop.ScreenSleepEvent;

import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;

public class _4ImpShorterVersionOneToTenUsing2Threads {

	private static int counter = 0;
	private static final int Limit = 10;
	private static Object lock = new Object();

	private static void increment() throws InterruptedException {
		synchronized (lock) {
			while (counter < Limit) {
				if ((Thread.currentThread().getName().equals("odd") && counter % 2 == 0)
						|| (Thread.currentThread().getName().equals("even") && counter % 2 != 0)) {
					System.out.println(Thread.currentThread().getName() + " " + (++counter));
					lock.notify();
				} else {
					lock.wait();
				}
			}
		}
	}

	public static void main(String[] args) {
		Runnable run1 = () -> {
			try {
				increment();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		};
		Thread t1 = new Thread(run1,"odd");
		Thread t2 = new Thread(run1,"even");
		t1.start();t2.start();

	}
}
