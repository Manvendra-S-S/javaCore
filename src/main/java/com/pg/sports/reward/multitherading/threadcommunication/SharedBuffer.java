package com.pg.sports.reward.multitherading.threadcommunication;

import java.util.LinkedList;
import java.util.Queue;
 
public class SharedBuffer {

	private Queue<Integer> sharedBuffer = new LinkedList<Integer>();
	private int maxBuffer = 5;
	
	public synchronized void producer(int i ) throws InterruptedException {
		while(sharedBuffer.size() ==maxBuffer)
		{
			wait();
		}
		sharedBuffer.add(i);
		System.out.println("Value added to queue from producer:"+i);
		notify();
	}
	
	public synchronized void consumer() throws InterruptedException
	{
		while(sharedBuffer.isEmpty()) {
			wait();
		}
		int cosumed = sharedBuffer.poll();
		System.out.println("Value consumer from queue at consumer"+cosumed);
		notify();
	}
}
