package com.pg.sports.reward;

public class B extends Test{

	public int a =5;
	public static void main(String[] args) {
		Test t = new B();
//		System.out.println(t.a);
		t.method();
		t.method2();
	}
	public void method()
	{
		System.out.println("Child");
	}
	
	public static void method2()
	{
		System.out.println("Child static method ");
	}
	
}
