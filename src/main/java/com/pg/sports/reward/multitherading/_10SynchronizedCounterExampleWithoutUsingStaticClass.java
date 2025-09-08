package com.pg.sports.reward.multitherading;

public class _10SynchronizedCounterExampleWithoutUsingStaticClass {
	
		private int count=0;
		
		// SynsynchronizedCounterExamplechronized method to increment the counter , if not synchronized values will be overridden by opposite threads resulting in decreased value 
//		 Synchronization: The synchronized keyword prevents race conditions by ensuring only one thread executes the increment() method at any given time.
		public synchronized void increment()
		{
			System.out.println(Thread.currentThread().getName()+" "+count);
			count++;
		}
		public synchronized int getCount() { 
			return this.count;
		}
		
	public static void main(String[] args) {
		
		_10SynchronizedCounterExampleWithoutUsingStaticClass object = new _10SynchronizedCounterExampleWithoutUsingStaticClass();
		Runnable task = () -> {
			for(int i=0;i<=10;i++)
			{
				object.increment();
			}
		};
		
		Thread one= new Thread(task);
		Thread two= new Thread(task);
		one.start();
		two.start();
		
		  // Wait for threads to complete , otherwise incomplete counter value will be printed
		try {
			one.join();
			two.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println(object.getCount());
	}

}
