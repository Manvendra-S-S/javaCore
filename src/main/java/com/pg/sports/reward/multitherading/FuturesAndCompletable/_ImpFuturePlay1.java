package com.pg.sports.reward.multitherading.FuturesAndCompletable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

//two kind of threads : Platform(1 mb by default, very costly hence uses threadpool and mostly avoided ) , Virtual thread (far better light weight in kb..jdk21 )
//threadpool is soln(takes care of creation , utilixation and exception as well) - tomcat created 200 thread by default , this limits the threads and crash is prevented

//task abstraction : runnable , callable  (Interface )
//ThreadPool(concept) abstraction : Executor Service(Implementation)  (Interface )

//Runnable does not return anything , callable returns or throws exception , both are functional interface 

public class _ImpFuturePlay1 {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newFixedThreadPool(3);//uses factory design pattern 
		for (int i = 0; i < 3; i++) {
			executor.submit(() -> {
				System.out.println("Basic executor : using " + Thread.currentThread().getName());
				try {
					Thread.currentThread().sleep(2);
				} catch (InterruptedException e) {
				}
			});
		}
		Future<String> submit2 = executor.submit(() -> {
			return doSimpleTask(3); // return means callable ;
		});
		Future<String> submit3 = executor.submit(() -> {
			return doSimpleTask(5);
		});

		System.out.println(submit3.get());
		System.out.println(submit2.get());//although task 3 already got completed but above get() will keep the main flow blocked  so  processing
//		happened efficiently and parallely , but due to get() , we could not process result efficiently...Future shortcoming 
		System.out.println("blocked code got released");
		//not suitable for reactive programming , hence not preferred where high scalibilty is required 
		//only suitable for imperative programming which is old style 
		//also no method available for completing the future ... you need to wait till the perticular future is completed 
		//for this almighty CompletableFuture came 
	}

	private static String doSimpleTask(int sec) throws InterruptedException {
		TimeUnit.SECONDS.sleep(sec);
		System.out.println(Thread.currentThread().getName() + "completed");
		return Thread.currentThread().getName() + "returned";
	}
}
