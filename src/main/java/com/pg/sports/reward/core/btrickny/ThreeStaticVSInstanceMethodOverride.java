package com.pg.sports.reward.core.btrickny;

class Parent {
    static void greet() { System.out.println("Hello from Parent"); }
    void say() { System.out.println("Instance from Parent"); }
}

class Child extends Parent {
    static void greet() { System.out.println("Hello from Child"); }
    void say() { System.out.println("Instance from Child"); }
}

public class ThreeStaticVSInstanceMethodOverride {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.greet();//Method Overhiding :obj.greet() is resolved at compile time based on reference type, which is Parent
        obj.say();//method overriding :Instance methods are overridden and resolved at runtime, so say() from Child is called. 
    }
}

