package com.pg.sports.reward.java8.optionalClass;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {

        // ✅ Using Optional.of with non-null value
        Optional<String> opt1 = Optional.of("OpenAI");
        System.out.println("Optional.of(\"OpenAI\"): " + opt1);
        System.out.println("opt1.get(): " + opt1.get());

        // ❌ Using Optional.of with null (will throw NullPointerException)
        try {
            Optional<String> opt2 = Optional.of(null); // ❌
        } catch (NullPointerException e) {
            System.out.println("Optional.of(null) throws: " + e);
        }

        // ✅ Using Optional.ofNullable with non-null
        Optional<String> opt3 = Optional.ofNullable("ChatGPT");
        System.out.println("Optional.ofNullable(\"ChatGPT\"): " + opt3);

        // ✅ Using Optional.ofNullable with null
        Optional<String> opt4 = Optional.ofNullable(null);
        System.out.println("Optional.ofNullable(null): " + opt4); //Optional.empty

        // ✅ Safe access with isPresent()
        if (opt3.isPresent()) {
            System.out.println("opt3 is present: " + opt3.get());
        }

        // ✅ Using orElse()
        String value = opt4.orElse("Default Value");
        System.out.println("opt4.orElse: " + value);

        // ✅ Using ifPresent()
        opt1.ifPresent(val -> System.out.println("opt1 contains: " + val));

        // This works because we give Java enough context to infer types
        Optional<String> maybeNull = Optional.ofNullable(null);
        String result = maybeNull
        	    .map(String::toUpperCase)
        	    .orElse("Fallback");

        	System.out.println(result);

    }
}

