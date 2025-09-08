package com.pg.sports.reward.multitherading.threadPool;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
//Benefits of Using a Thread Pool:
//Performance: Reduces the overhead of thread creation and destruction.
//Resource Management: Controls the number of threads to prevent resource exhaustion.
//Reuseability: Reuses threads for multiple tasks, optimizing resource usage.
//You can experiment with other types of thread pools, such as:
//
//Executors.newCachedThreadPool(): Creates a pool with dynamically adjustable threads.
//Executors.newSingleThreadExecutor(): Creates a single-threaded pool.
//Executors.newScheduledThreadPool(): For scheduled or periodic task execution.
public class ThreadPoolDemo {
	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(3); //newFixedThreadPool is also referred as execution policy 
		for(int i=1;i<10;i++)
		{int j = i;
			Runnable task = () -> {
				System.out.println("Task "+j+" by thread "+Thread.currentThread().getName());
				try {
					Thread.sleep(1000);//simulate some work;
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				System.out.println(Thread.currentThread().getName()+" is free now !!");
			};
			executor.submit(task);
		}
	}
}

//Sample Output:
//Output may vary depending on how the tasks are scheduled and executed by the thread pool:
//
//Task 1 is being executed by pool-1-thread-1
//Task 2 is being executed by pool-1-thread-2
//Task 3 is being executed by pool-1-thread-3
//Task 1 completed by pool-1-thread-1
//Task 4 is being executed by pool-1-thread-1
//Task 2 completed by pool-1-thread-2
//Task 5 is being executed by pool-1-thread-2
//Task 3 completed by pool-1-thread-3
//Task 6 is being executed by pool-1-thread-3
//Task 4 completed by pool-1-thread-1
//Task 7 is being executed by pool-1-thread-1
//...
//Observations:
//Only 3 threads (pool-1-thread-1, pool-1-thread-2, and pool-1-thread-3) handle the tasks because the pool size is 3.
//Once a thread finishes a task, it picks up the next task from the queue.
