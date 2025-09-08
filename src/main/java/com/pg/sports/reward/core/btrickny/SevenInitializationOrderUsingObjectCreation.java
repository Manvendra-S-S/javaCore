package com.pg.sports.reward.core.btrickny;
class Parent1 {
    static { System.out.println("Parent static block"); }
    int p = print("Parent instance var");
    { System.out.println("Parent instance block"); }
    Parent1() {
        System.out.println("Parent constructor");
    }
    int print(String msg) {
        System.out.println(msg);
        return 1;
    }
}

class Child1 extends Parent1 {
    static { System.out.println("Child static block"); }
    int c = print("Child instance var");
    { System.out.println("Child instance block"); }
    Child1() {
        System.out.println("Child constructor");
    }
}

public class SevenInitializationOrderUsingObjectCreation {
    public static void main(String[] args) {
        Child1 obj = new Child1();
    }
}

//Output: 
//	Parent static block
//	Child static block
//	Parent instance var
//	Parent instance block
//	Parent constructor
//	Child instance var
//	Child instance block
//	Child constructor

//🧠 So What’s the Actual Order?
//Order	What Executes
//1️⃣	Static blocks of Superclass (once per classload)
//2️⃣	Static blocks of Subclass (once per classload)
//3️⃣	Instance variables & instance blocks of Superclass
//4️⃣	Constructor of Superclass
//5️⃣	Instance variables & instance blocks of Subclass
//6️⃣	Constructor of Subclass
