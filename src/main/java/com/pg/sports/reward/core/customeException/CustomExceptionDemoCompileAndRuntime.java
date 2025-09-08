package com.pg.sports.reward.core.customeException;

//Full Demo: Custom Compile-Time and Run-Time Exceptions in One File

class InvalidAgeException extends Exception { // Custom Checked (Compile-Time) Exception
 public InvalidAgeException(String message) {
     super(message);//So when you call super(message);, you're passing the error message to the base class Exception.
//     super(message) sets the exception message, which is later accessible via:
//    	 e.getMessage(); // returns the message passed to super()
 }
}

class InvalidInputException extends RuntimeException { // Custom Unchecked (Run-Time) Exception
 public InvalidInputException(String message) {
     super(message);
 }
}

public class CustomExceptionDemoCompileAndRuntime {

 // Method that throws compile-time (checked) exception
 static void validateAge(int age) throws InvalidAgeException {
     if (age < 18) {
         throw new InvalidAgeException("❌ Age must be 18 or above.");
     } else {
         System.out.println("✅ Age is valid: " + age);
     }
 }

 // Method that throws run-time (unchecked) exception
 static void validateInput(String input) {
     if (input == null || input.isBlank()) {
         throw new InvalidInputException("❌ Input cannot be null or blank.");
     } else {
         System.out.println("✅ Valid Input: " + input);
     }
 }

 public static void main(String[] args) {
     // Handle checked exception with try-catch
     try {
         validateAge(16); // Will throw InvalidAgeException
     } catch (InvalidAgeException e) {
         System.out.println("Handled Checked Exception: " + e.getMessage());
     }

     // Unchecked exception - optional to handle  
     validateInput(""); // Will throw InvalidInputException at runtime
 }
}

