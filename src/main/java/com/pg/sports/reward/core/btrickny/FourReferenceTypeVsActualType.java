package com.pg.sports.reward.core.btrickny;

class A {
    void show() { System.out.println("A"); }
    void onlyInA() { System.out.println("only in A"); }
}

class BB extends A {
    void show() { System.out.println("B"); }
    void onlyInBB() { System.out.println("only in B"); }
}

public class FourReferenceTypeVsActualType {
    public static void main(String[] args) {
        A obj = new BB();  // 👈 Actual object is B, but reference is A

        obj.show();       // ✅ OK — method exists in A (overridden in B)
        obj.onlyInA();    // ✅ OK — method exists in A
//        obj.onlyInBB();    // ❌ Compile-time error! not visible to A

        //        🔍 Why the Error?
//        		At compile time, Java sees obj is of type A.
//        		It checks: "Does A have a method onlyInB()?"
//        		→ Nope, so it throws a compile-time error, even though the actual object is of type B.
//        obj.show();  // B's show() is called — dynamic dispatch (polymorphism)
//        Because actual object is B, Java will execute the overridden method from B.
//        COZ -> At compile time, Java checks which methods or variables are allowed based on the reference type, not the actual object type.

//        🔁 Summary:
//        	Stage	Controlled By
//        	Compile-time method access	✅ Reference type
//        	Runtime method execution	✅ Object type
    
    }
}
