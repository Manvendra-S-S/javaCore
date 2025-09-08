package com.pg.sports.reward.dynamicPolymorphism;

public class MainClass {

	public static void main(String[] args) {
			Parent p = new Parent();
			Child c = new Child();
			
			Parent parent = new Child(); //parent is reference varilable , child is address variable 
			
			p.sound(); //  Parent Parent
			c.sound();//Child Child
			parent.sound(); //child will be called , dynamic polymorphism or method overiding  
			System.out.println(p.name);//I am a Parent
			System.out.println(c.name);//I am a Child
			//***** V Imp scenario *********
			System.out.println(parent.name); //parent only will be called , no dynamic polymophisn 
//			data members (fields) cannot be overridden.
//			📌 They are shadowed, not overridden. Access is based on the reference type, not the object type.
//			Only methods support true overriding.
			
			

	}

}
