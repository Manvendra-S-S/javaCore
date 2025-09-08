package com.pg.sports.reward.java8.functionalInterfaces;

import java.util.Date;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class SupplierDemo {
//	Supplier as name suggests it only supplies the output , SAM get() , doesnt take any input , hence chaining is also not possible as chaining requires input 
	//Write once use anywhere 
	public static void main(String[] args) {
		Supplier<Date> date= () ->  new Date();
		System.out.println(date.get());
	
		Supplier<Double > s = Math::random;
		Stream.generate(s).limit(5).forEach(i -> System.out.println(i));
		
	}
}
