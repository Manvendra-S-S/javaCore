package com.pg.sports.reward.multitherading.FuturesAndCompletable;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
 
public class _ImpCompletableFuture {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		Supplier<String> supplier = doSimpleTask(1);
		Supplier<String> supplier2 =  doSimpleTask(5);//java8 suppiier , FI
		CompletableFuture<Void> completableFuture = 
				CompletableFuture.supplyAsync(supplier)//reactive programming 
				.thenCombine(CompletableFuture.supplyAsync(supplier2),(a,b)->(a+b))
				.thenAccept(System.out::println);
				System.out.println("Code flow never got blocked guys !!");
			completableFuture.join(); //Avoid using .join() or .get() because they block thread in application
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
