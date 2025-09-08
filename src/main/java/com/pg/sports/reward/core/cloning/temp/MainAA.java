package com.pg.sports.reward.core.cloning.temp;

public class MainAA {
	public static void main(String[] args) throws CloneNotSupportedException {
		AA a = new AA();
		a.setA("Aman");
		AA clonedA = (AA)a.clone();
		System.out.println(a.getA() ); //Aman
		System.out.println(clonedA.getA() ); //Aman
		System.out.println(clonedA == a);//false as it is just shallow copy
		a.setA("B");
		System.out.println(a.getA() ); //B
		System.out.println(clonedA.getA() ); //Aman
		
	}
}
