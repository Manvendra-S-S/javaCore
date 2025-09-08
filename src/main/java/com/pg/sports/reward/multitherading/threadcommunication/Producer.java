package com.pg.sports.reward.multitherading.threadcommunication;

public class Producer implements Runnable{
	private SharedBuffer sharedBuffer;
	
	public Producer(SharedBuffer buffer) {
		this.sharedBuffer = buffer;
	}

	@Override
	public void run() {
		for(int i=0;i<10;i++)
			{
			try {
				sharedBuffer.producer(i);
				Thread.sleep(1000);//simulate some work 
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			}
	}
	
}
