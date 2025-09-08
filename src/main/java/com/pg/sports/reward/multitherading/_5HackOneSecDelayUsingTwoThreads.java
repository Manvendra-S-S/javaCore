package com.pg.sports.reward.multitherading;

public class _5HackOneSecDelayUsingTwoThreads {

	public static void main(String[] args) throws InterruptedException {
		
		Runnable run = () -> {
			for(int i=0;i<=10;i++)
			{
				System.out.println(Thread.currentThread().getName()+" : "+i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}; 
		
		Runnable alphabets = () -> {
			for(char i='a';i<='k';i++)
			{
				System.out.println(Thread.currentThread().getName()+" : "+i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}; 
	
		Thread thread1 = new Thread(run);
		Thread thread2 = new Thread(alphabets);
		thread1.start();
		thread2.start();
		
	}
}
