package com.pg.sports.reward.multitherading;

public class _3ThreadWithoutExtendingOrImplementing {

	public static void main(String[] args) {
		
		Runnable printNumbers = () -> {
			for(int i=0;i<10;i++)
			System.out.println("Thread 1 "+i);
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		};
		
//		1) it also takes runnable interface object / method referencing / lambda expressions /of on jdk21 and above
		Thread thread2 = new Thread(() -> {
			for(char i='a';i<= 't';i++)
				System.out.println("Thread 2 "+i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
		});
		
		Thread thread1 = new Thread(printNumbers);
		thread1.start();
		thread2.start();
		
//		Or via method referencing  
		Thread t1 = new Thread(_3ThreadWithoutExtendingOrImplementing::threadplay);
		t1.start();
		
		
	}

	static void threadplay() {
		System.out.println("Thread execution via method referencing ::");
	}
	
}
