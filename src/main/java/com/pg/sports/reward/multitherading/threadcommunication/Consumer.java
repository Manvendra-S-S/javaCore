package com.pg.sports.reward.multitherading.threadcommunication;

public class Consumer implements Runnable{

	private SharedBuffer sharedBuffer;
	
	public Consumer(SharedBuffer buffer) {
		this.sharedBuffer = buffer;
	}

	@Override
	public void run() {
		for(int i=0;i<10;i++)
		{
			try {
				sharedBuffer.consumer();
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	
}
