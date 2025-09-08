package com.pg.sports.reward.multitherading.threadcommunication;

public class Engine {

	public static void main(String[] args) {
		SharedBuffer buffer = new SharedBuffer();
		Thread t1 = new Thread(new Producer(buffer));
		Thread t2 = new Thread(new Consumer(buffer));
		t1.start();
		t2.start();
	}
}
