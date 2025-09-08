package com.pg.sports.reward.core.btrickny;

//class A {
//    void show() { System.out.println("A"); }
//}
//
//class B extends A {
//    void show() { System.out.println("B"); }
//}
//
//class C extends B {
//    void show() { System.out.println("C"); }
//}

public class TwoMultiplevelInheritanceTricky {
    public static void main(String[] args) {
//        A obj = new C();  //A is reference variable and C is actual object  , A is parent/mother and C is child so Mother can hold child inside him !
//        obj.show();  //output : "C"  basic method overriding and c is the actual object stored inside A . .
//        
//        A obj2 = new A();//Mother object
//        C c = (C)obj2; //trying to hold inside child reference , which is not possible .
//        c.show(); //ClassCastException coz downcasting , A is parent/mother and C is child , Child can never hold mother inside him !
    	
//    	✅ How to Prevent Exception:
//    		Use instanceof:
//
//    		if (obj instanceof C) {
//    		   C realObj = (C) obj;
//    		} else {
//    		   System.out.println("Cannot cast — not a C object.");
//    		}
    	
    }
}
