package com.pg.sports.reward.java8.functionalInterfaces;

import java.util.function.Predicate;

public class PredicateDemo {
	//Predicate is mainly used for boolean structures 
	//SAM test() 
	//write once structure use everywhere you want 
	//chaining using and,negate and test  
	public static void main(String[] args) {
		String str = "Testing";
		Predicate<String> checkLength = s -> s.length()>5;
		System.out.println(checkLength.test(str));
		Predicate<String> even = s -> s.length()%2==0;
		even.test(str);
		System.out.println(even.test(str));
		System.out.println(checkLength.and(even).test(str));
		System.out.println(checkLength.and(even).negate().test(str));
		}	
	}
	
