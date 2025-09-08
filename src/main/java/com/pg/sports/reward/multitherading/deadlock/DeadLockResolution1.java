package com.pg.sports.reward.multitherading.deadlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockResolution1 {	
//	tryLock() will try to acquire the lock immediately and return a boolean result:
//		true: If the lock was successfully acquired.
//		false: If the lock could not be acquired because another thread holds the lock.
	
//	boolean tryLock(long time, TimeUnit unit) throws InterruptedException;
//	time: The maximum time the thread should wait to acquire the lock.
//	unit: The time unit of the time argument (TimeUnit.SECONDS, TimeUnit.MILLISECONDS, etc.). -- updated method 

	
	private final static Lock lock1 = new ReentrantLock();
	private final static Lock lock2 = new ReentrantLock();
	public static void main(String[] args) {
		Thread t1 = new Thread(() -> {
			try {
                if (lock1.tryLock()) {
                    System.out.println(Thread.currentThread().getName() + " locked lock1");
                    Thread.sleep(500);
                    if (lock2.tryLock()) {
                        System.out.println(Thread.currentThread().getName() + " locked lock2");
//                        lock2.unlock();
                        Thread.sleep(500);
                    }
                    else{
                    	System.out.println(Thread.currentThread().getName()+"could not acquire  lock2");
                    }
                    lock1.unlock();
                } else
                	System.out.println(Thread.currentThread().getName()+"could not acquire  lock1");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
		});
		
		Thread t2 = new Thread(() -> {
			try {
				if(lock2.tryLock())
				{
						System.out.println(Thread.currentThread().getName()+"locked lock2");			
						Thread.sleep(50);
						if(lock1.tryLock())
						{
							System.out.println(Thread.currentThread().getName()+"locked locked1");
							lock1.unlock();
						}
						else {
							System.out.println(Thread.currentThread().getName()+"could not acquire  locked1");
						}	
						lock2.unlock();				
				}else 
					{
					System.out.println(Thread.currentThread().getName()+"could not acquire  lock2");
					}
			}
		catch (Exception e) {
				e.printStackTrace();
			}
		});
		
       
		t1.start();
		t2.start();
	}
}
