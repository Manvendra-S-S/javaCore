package com.pg.sports.reward.equals_hashcode;

import java.util.function.BiConsumer;

import com.pg.sports.reward.entity.Employee;

public class Main {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "A");
		Employee e2 = new Employee(1, "A");
		System.out.println("Shallow comparision ::"+(e1 == e2));
		System.out.println("Deep comparision ::"+(e1 .equals(e2)));
//	
		int max = Integer.MIN_VALUE;
		System.out.println("max::"+max);	
		
		BiConsumer<Integer, Integer> biConsumer = (a,b) -> {
			a = a*a;
			System.out.println(a+b);
			};
		biConsumer.accept(2, 3);
	}
}
