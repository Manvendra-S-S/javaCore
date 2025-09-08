package com.pg.sports.reward.multitherading;

public class _2ThreadViaImplementingRunnable implements Runnable{
	
	@Override
	public void run() {
		for(int i=0 ; i <10 ;i++)
		{
			System.out.println(Thread.currentThread().getName()+": "+i);
//			Why this.getName() Fails
//			this refers to the Runnable instance, not the Thread instance.
//			Since Runnable does not have a getName() method (it's not a subclass of Thread), calling this.getName() results in a compilation error.
		}
	}
	
	public static void main(String[] args) {
		_2ThreadViaImplementingRunnable task = new _2ThreadViaImplementingRunnable();
	Thread thread1 = new Thread(task);
	thread1.setDaemon(true);
	thread1.setName("ThreadOne");
	thread1.start();
	
	Thread threadTwo = new Thread(task);
	threadTwo.setName("ThreadTwo");
	threadTwo.start();
	
	
	}
}
