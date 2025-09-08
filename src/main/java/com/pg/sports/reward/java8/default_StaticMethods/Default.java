package com.pg.sports.reward.java8.default_StaticMethods;

public interface Default {

	void method();	

	default void method2() {
		System.out.println("default method" );
	}
	
	static void utilityMethod() {
		System.out.println("utilityMethod");
	}
}
