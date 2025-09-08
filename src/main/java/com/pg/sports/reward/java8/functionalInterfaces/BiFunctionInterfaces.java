package com.pg.sports.reward.java8.functionalInterfaces;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class BiFunctionInterfaces {

	public static void main(String[] args) {
		BiConsumer<Integer,Integer> add= (a,b)->System.out.println( a+b);
		
		BiFunction<Integer, Integer, String> add1= (a,b) -> (a+b)+" " ;
		
		BiPredicate<Integer, Integer> isFive = (a,b) -> a+b >5 ;
		
		add.accept(4, 5);
		System.out.println(add1.apply(4,5));
		 System.out.println(isFive.test(3, 3));
 	}
}
