package com.pg.sports.reward.java8.functionalInterfaces;

import java.util.function.Function;

public class FunctionDemo {
	//Function is mainly used for where  object is input and object type out put 
	//SAM is apply
	//chain using andThen(),compose()
	
	public static void main(String[] args) {		
		Function<Integer, Integer> squareMe = i -> i*i;
		System.out.println("Square Me "+squareMe.apply(3));
		
		Function< Integer, Integer> cube = i -> i*i*i;
		System.out.println("Cube Me "+cube.apply(2));
		
		System.out.println(cube.andThen(squareMe).apply(5));//first cube will be executed then square 
		System.out.println(cube.compose(squareMe).apply(5)); //first square will be executed then square 
	}
}