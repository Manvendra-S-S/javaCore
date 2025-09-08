package com.pg.sports.reward.core.btrickny;

abstract class Animal1 {
    Animal1() {
        System.out.println("Animal Constructor");
        sound();  // 👈 overridden method
    }

    Animal1(String name) {
        System.out.println("Animal Constructor with name: " + name);
    }

    abstract void sound();
}

class Dog1 extends Animal1 {
    Dog1() {
        super("Doggo");  // 👈 calls overloaded constructor
        System.out.println("Dog Constructor");
    }

    void sound() {
        System.out.println("Bark!");
    }
}

public class SixAbstractClassOverridenConstructor {
    public static void main(String[] args) {
        Dog1 d = new Dog1();
    }
}
//Animal Constructor with name: Doggo
//Dog Constructor


//🧠 When a child class object is created, the parent constructor always runs first but
//Because you're explicitly calling super("Doggo"),
//Java does not call the default constructor Animal() — it jumps directly to overloaded constructor

//✅ Recap:
//Situation											What Happens
//super() (or no super() at all)				Java calls the default constructor of parent
//super("...") (explicit)							Java calls that overloaded constructor, and skips the default one

//⚠️ Bonus Tip:
//Even though the parent constructor runs first, if it calls an overridden method (like sound()), and child class fields aren't initialized yet — it can lead to unexpected behavior!
