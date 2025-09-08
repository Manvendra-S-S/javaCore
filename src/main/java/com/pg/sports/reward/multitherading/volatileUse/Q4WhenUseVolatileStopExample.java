package com.pg.sports.reward.multitherading.volatileUse;

//The volatile keyword is perfect when you need visibility but not atomicity. A perfect scenario is when one thread 
//writes and other threads read a simple flag or status variable.
//	✔ Flags (boolean running)
//	✔ Status indicators (volatile boolean isReady;)
//	✔ One-time events (volatile boolean initialized;)
//	 Perfect Scenario: Volatile for Stop Signal
	class Task implements Runnable {
	    private volatile boolean running = true; // Volatile ensures visibility
	    @Override
	    public void run() {
	        System.out.println("Task started...");
	        while (running) {
	            // Do some work
	        }
	        System.out.println("Task stopped.");
	    }
	    public void stop() {
	        running = false; // This change is immediately visible to all threads
	    }
	}

	public class Q4WhenUseVolatileStopExample  {
	    public static void main(String[] args) throws InterruptedException {
	        Task task = new Task();
	        Thread workerThread = new Thread(task);
	        workerThread.start();

	        Thread.sleep(2000); // Let the task run for 2 seconds
	        System.out.println("Requesting stop...");
	        task.stop(); // Changing volatile variable

	        workerThread.join(); // Wait for thread to finish
	        System.out.println("Main thread exits.");
	    }
	}

