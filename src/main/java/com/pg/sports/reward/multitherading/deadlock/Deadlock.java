package com.pg.sports.reward.multitherading.deadlock;

public class Deadlock {

	private static final Object resource1 = new Object();
	private static final Object resource2 = new Object();
	
	public static void main(String[] args) {
		Runnable process1 = () -> {	
		synchronized(resource1) //synchronized block lock resource1
			{
				try {
					System.out.println("Thread1 has locked resource1"+Thread.currentThread().getName());
					Thread.sleep(1000);//work is happening
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				System.out.println("Thread1 is waiting for resource2");//so unless thread acquires lock on another resource , Thread will be stuck here 
					synchronized (resource2) {
						System.out.println("Thread1 has locked resource2");	
				}
			}
		};
		
		Runnable process2 = () -> {	
			synchronized(resource2) //synchronized block 
				{
					try {
						System.out.println("Thread2 has locked resource2"+Thread.currentThread().getName());
						Thread.sleep(1000);//work is happening
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					System.out.println("Thread2 is waiting for resource1");//so unless thread acquires lock on another resource , Thread will be stuck here 
						synchronized (resource1) {
							System.out.println("Thread2 has locked resource1 ");	
					}
				}
			};	
			
			Thread t1 = new Thread(process1);
			Thread t2 = new Thread(process2);
			t1.start();
			t2.start();
		}
	}
