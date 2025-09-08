package com.pg.sports.reward.java8.functionalInterfaces;

import java.util.function.Consumer;

public class ConsumerDemo {

	//Consumer only consumer/accepts, returns nothing , mainly used where you just want to perform action like db connection etc 
	//SAM accept()
	//chaining via andThen only 
	
	public static void main(String[] args) {
		Consumer<Integer> square = i -> System.out.println("squaring value "+i*i);
		square.accept(5);
		
		Consumer<Integer> doubleMe = i -> {
			System.out.println("double value "+i*2);
			};
		square.accept(5);
		doubleMe.accept(4);
		square.andThen(doubleMe).accept(3);
		
	}
}
