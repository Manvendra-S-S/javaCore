package com.pg.sports.reward.dynamicPolymorphism;

public class Child extends Parent{
	public String name ="I am a Child";
	
	public String  sound() {
		System.out.println("Child Child");
		return "A";
	}
	
	//******* Integer is child class of Object ,  hence will be allowed but "int" wont be allowed as primitive data type hence covariant return rule breaks
	public Integer print() {
		System.out.println("child class is trying to return Int");
		return null;
	}
	
//	public Parent() {
//		name = "Aman";
//	}
}
