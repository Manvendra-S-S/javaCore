package com.pg.sports.reward.multitherading;

public class _9SynchronizedCounterExample {
	
	 static class Counter { // we used static class as we wanted to avoid creating class object then calling using class object , we took easier way as one object 
		//reference is enough , so we instead of making only methods static we made whole class static , now we can create object of Counter directly otherwise 
		 //synchronizedCounterExampleObject.new Counter() we need to do for object creation . 
		 //NOTE : If we have made class static no need to mention in data members
		private int count=0;
		public synchronized void increment()
		{
			count++;
		}
		 // Synchronized method to increment the counter , if not syncronized values will be overridden by opposite threads resulting in decreased value 
		//		Synchronization: The synchronized keyword prevents race conditions by ensuring only one thread executes the increment() method at any given time.
		public synchronized int getCount() { 
			return this.count;
		}
		
	}
	public static void main(String[] args) throws InterruptedException {
		
//		SynchronizedCounterExample synchronizedCounterExample = new SynchronizedCounterExample();
//		Counter counter = synchronizedCounterExample.new Counter();
		
		Counter counter = new Counter();
		
		Runnable task = () -> {
			for(int i=0;i<=10;i++)
			{
				counter.increment();
				System.out.println(i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		};
		
		Thread one= new Thread(task);
		Thread two= new Thread(task);
		one.start();
		two.start();
		
		  // Wait for threads to complete , otherwise incomplete counter value will be printed
			one.join();
			two.join();
	
		System.out.println(counter.getCount());
	}

}
