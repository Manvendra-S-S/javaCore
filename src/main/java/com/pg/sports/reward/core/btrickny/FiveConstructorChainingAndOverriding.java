package com.pg.sports.reward.core.btrickny;

class Animal {
    Animal() {
        System.out.println("Animal Constructor");
        sound(); //bad practice , as this can be overridden leading to unexpected processing 
    }

    Animal(String name){
    	System.out.println("Overloaded constructor called "+name);
    }
    
    void sound() { System.out.println("Generic Sound"); }
}

class Dog extends Animal1 {
    Dog() {
        System.out.println("Dog Constructor");
    }

    void sound() { System.out.println("Bark"); }
}

public class FiveConstructorChainingAndOverriding {
    public static void main(String[] args) {
        Dog d = new Dog();
    }
}
//Output :
//	Animal Constructor
//	Bark
//	Dog Constructor

//✅ Why?
//When creating Dog, Animal() constructor is called first.
//Inside Animal(), it calls sound().
//But sound() is overridden in Dog, and even though the Dog constructor hasn’t run yet, Java uses the overridden version!
//So Bark is printed even before Dog() runs.
//⚠️ This is dangerous — avoid calling overridden methods in constructors because the child class may not be fully initialized!
