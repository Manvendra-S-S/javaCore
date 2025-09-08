package com.pg.sports.reward.multitherading;

public class _6JoinUseCase {
//	The join() method in Java is used to ensure that one thread completes its execution before another thread starts or continues its work. It is particularly useful in scenarios where thread synchronization or sequential execution is required.
	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(() -> {
				for (int i = 0; i < 20; i++) {
					System.out.print(Thread.currentThread().getName()+" "+i+" , ");
				}	
			});
		
			Thread t2 = new Thread(() -> {
					for (int i = 0; i < 1000000000; i++) {
						System.out.println(Thread.currentThread().getName()+" "+i);
					}
			});
			t1.start();
			t1.join();
			System.out.println("\n");
			t2.setDaemon(true);
			t2.start();
			
	}
}
