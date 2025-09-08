package com.pg.sports.reward.multitherading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

//two kind of threads : Platform(1 mb by default, very costly hence uses threadpool and mostly avoided ) , Virtual thread (far better light weight in kb..jdk21 )
//threadpool is soln - tomcat created 200 thread by default , this limits the threads and crash is prevented
//task abstraction : runnable , callable  (Interface )
//ThreadPool(concept) abstraction : Executor Service(Implementation)  (Interface )
//Runnable does not return anything , callable returns or throws exception , both are functional interface 
public class Practice {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		Supplier<String> supplier = doSimpleTask(1);
		Supplier<String> supplier2 =  doSimpleTask(5);
		CompletableFuture<Void> completableFuture = 
				CompletableFuture.supplyAsync(supplier)
				.thenCombine(CompletableFuture.supplyAsync(supplier2),(a,b)->(a+b))
				.thenAccept(System.out::println);
				System.out.println("Code flow never got blocked guys !!");
			completableFuture.join();
	}

	private static Supplier<String> doSimpleTask(int sec) throws InterruptedException {
		return () -> {
			try {
				TimeUnit.SECONDS.sleep(sec);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName()+" processed");
			return Thread.currentThread().getName()+"-returned";
		};		
	}

}
