package com.pg.sports.reward.core.JVMMemory;

public class MemoryExample {

    // 🔹 Method Area: Stores static variables and class metadata
    static int staticCount = 100; // Stored in Method Area

    // 🔹 Heap: All instance variables are stored in the object in Heap
    String message = "Hello";     // message reference is in heap, "Hello" goes to String Pool (Method Area)
    int number = 42;              // Primitive stored directly inside object in Heap

    public void show() {
        // 🔹 Stack: Local variable stored in current thread's stack frame
        String localMsg = "Hi";   // "Hi" → String Pool (Method Area), localMsg ref → Stack
        int temp = 5;             // temp is a local primitive → Stack

        System.out.println(message + " " + number + " " + localMsg + " " + temp);
    }

    public static void main(String[] args) {
        // 🔹 Stack: Reference variable obj is stored in Stack
        MemoryExample obj = new MemoryExample();  // obj → reference in Stack, object → Heap

        obj.show(); // New stack frame is created for show() method
    }
}

