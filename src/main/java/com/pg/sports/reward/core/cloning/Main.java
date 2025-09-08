package com.pg.sports.reward.core.cloning;

public class Main {
	public static void main(String[] args) throws CloneNotSupportedException {
			A a = new A(1, new B("A"));
			 A copyOfA = (A) a.clone();
			 
			a.setB(new B("B"));
			System.out.println(a.getB().toString());
			System.out.println(copyOfA.getB().toString());
	}
}
