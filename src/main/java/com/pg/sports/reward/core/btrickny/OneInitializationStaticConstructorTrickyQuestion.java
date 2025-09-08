package com.pg.sports.reward.core.btrickny;

class B {
    static { System.out.println("Static B"); }
    { System.out.println("Instance B"); }
   B() { System.out.println("Constructor B"); }
}

class C extends B {
    static { System.out.println("Static C"); }
    { System.out.println("Instance C"); }
    C() { System.out.println("Constructor C"); }
}

public class OneInitializationStaticConstructorTrickyQuestion {
    public static void main(String[] args) {
        C obj = new C();
//        🔷 Static loading
//        Happens only once — when the class is first used or loaded by the JVM.
//      🔄 Type								👣 Flow Order
//      Static block						Parent → Child (once)
//      Instance + Constructor		Parent → Child (per object)

        //before using C, Java checks that its parent (B) must also be loaded first.  
        // C extends B , hence B class is loaded first , which beans B static block will run as it is loaded at the time of compilation((Hence runs only once)) -> "Static B" printed, 
        // then C static block will run as it will be executed at the time of compilation only so  -> "Static C" printed
//        Now Java begins object creation of class C. Here's what happens:
//        First, super() (i.e., B’s constructor) is called.
//        Before that, B’s instance block runs.Instance block a.k.a initialization block hence it will always run before constructor , usually used to define default value 
//        Then B’s constructor runs.
//        Then C’s instance block runs.
//        Then C’s constructor runs.
                
    }
}
