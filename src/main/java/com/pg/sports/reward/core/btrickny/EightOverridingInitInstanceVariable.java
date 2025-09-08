package com.pg.sports.reward.core.btrickny;

class Parent3 {
    int val = init(); // calling overridable method

    Parent3() {
        System.out.println("Parent constructor");
    }

    int init() {
        System.out.println("Parent init()");
        return 1;
    }
}

class Child3 extends Parent3 {
    int childVal = 100;

    Child3() {
        System.out.println("Child constructor");
    }

    @Override
    int init() {
        System.out.println("Child init(), childVal = " + childVal);
        return 2;
    }
}

public class  EightOverridingInitInstanceVariable {
    public static void main(String[] args) {
        Child3 c = new Child3();
    }
}

//Output :
//	Child init(), childVal = 0
//	Parent constructor
//	Child constructor

//🧠 Why?
//Parent's instance variable val = init() is initialized first, during object creation.
//init() is overridden in Child, so Child's version is called.
//But since childVal isn’t initialized yet (Java is still inside Parent), its value is 0.
//Then Parent() constructor runs.
//Then childVal is initialized.
//Finally Child() constructor runs.
//⚠️ Takeaway:
//❗ Overridden methods can be called from superclass during construction,
//BUT subclass fields won’t be initialized yet.
//→ This can cause bugs or unexpected behavior.