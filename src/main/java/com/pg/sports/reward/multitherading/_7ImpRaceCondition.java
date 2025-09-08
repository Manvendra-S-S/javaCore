package com.pg.sports.reward.multitherading;

public class _7ImpRaceCondition {
	private int counter = 0;

	private  int increment() {
		return counter++;
	}

	public static void main(String[] args) throws InterruptedException {

		_7ImpRaceCondition raceCondition = new _7ImpRaceCondition();
	
		Thread t1 = new Thread(() -> {
			try {
				for (int i = 0; i < 2000000; i++)
					raceCondition.increment();
			} catch (Exception e) {
				e.printStackTrace();
			}
		});

		Thread t2 = new Thread(() -> {
			try {
				for (int i = 0; i < 2000000; i++)
					raceCondition.increment();
			} catch (Exception e) {
				e.printStackTrace();
			}
		});

		t1.start();
		t2.start();
		t1.join();
		t2.join();	
		System.out.println(raceCondition.counter);
		}
}
