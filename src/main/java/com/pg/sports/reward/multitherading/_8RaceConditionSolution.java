package com.pg.sports.reward.multitherading;

public class _8RaceConditionSolution {
	private int counter = 0;
	private synchronized int increment() {
		return counter++;
	}

	public static void main(String[] args) throws InterruptedException {

		_8RaceConditionSolution raceCondition = new _8RaceConditionSolution();

		Thread t1 = new Thread(() -> {
			try {
				for (int i = 0; i < 200000; i++) {
					raceCondition.increment();
					}
			} catch (Exception e) {
				e.printStackTrace();
			}
		});

		Thread t2 = new Thread(() -> {
			try {
				for (int i = 0; i < 200000; i++) {
					raceCondition.increment();
					}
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
