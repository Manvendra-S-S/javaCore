package com.pg.sports.reward.dynamicPolymorphism;

public class Parent {
	public String name ="I am a Parent";
	
	public Object	  sound() {
		System.out.println(" Parent Parent");
		return 1;
	}
	
	public Object print()
	{
		System.out.println("Parent has Object as return type");
		return name;
	}
	
	public Parent() {
		name = "Aman";
	}
	
}
