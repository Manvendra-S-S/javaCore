package com.pg.sports.reward.javaeight.strem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamExamples {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("alice", "bob", "charlie", "david", "eve", "frank");

        // 1. Convert each name to uppercase.
        List<String> upperCaseNames = names.stream()
                                           .map(String::toUpperCase)
                                           .collect(Collectors.toList());
        System.out.println("1. map: " + upperCaseNames); // [ALICE, BOB, CHARLIE, DAVID, EVE, FRANK]

        // 2. Filter names longer than 3 characters.
        List<String> filteredNames = names.stream()
                                          .filter(name -> name.length() > 3)
                                          .collect(Collectors.toList());
        System.out.println("2. filter: " + filteredNames); // [alice, charlie, david, frank]

        // 3. Sort the names in natural (alphabetical) order.
        List<String> sortedNames = names.stream()
                                        .sorted()
                                        .collect(Collectors.toList());
        System.out.println("3. sorted: " + sortedNames); // [alice, bob, charlie, david, eve, frank]

        // 4. Sort the names in reverse alphabetical order.
        List<String> sortedDesc = names.stream()
                                       .sorted(Comparator.reverseOrder())
                                       .collect(Collectors.toList());
        System.out.println("4. sorted (desc): " + sortedDesc); // [frank, eve, david, charlie, bob, alice]

        // 5. Remove duplicate names from the list.
        List<String> namesWithDuplicates = Arrays.asList("alice", "bob", "alice", "david", "bob");
        List<String> distinctNames = namesWithDuplicates.stream()
                                                        .distinct()
                                                        .collect(Collectors.toList());
        System.out.println("5. distinct: " + distinctNames); // [alice, bob, david]

        // 6. Limit the stream to the first 3 names.
        List<String> limitedNames = names.stream()
                                         .limit(3)
                                         .collect(Collectors.toList());
        System.out.println("6. limit: " + limitedNames); // [alice, bob, charlie]

        // 7. Skip the first 2 names in the stream.
        List<String> skippedNames = names.stream()
                                         .skip(2)
                                         .collect(Collectors.toList());
        System.out.println("7. skip: " + skippedNames); // [charlie, david, eve, frank]

        // 8. Peek to print each name while processing the stream.
        List<String> peekedNames = names.stream()
                                        .peek(name -> System.out.println("Processing: " + name))
                                        .collect(Collectors.toList());
        System.out.println("8. peek: " + peekedNames); // Processing messages + [alice, bob, charlie, david, eve, frank]

        // 9. Count the total number of names in the list.
        long count = names.stream().count();
        System.out.println("9. count: " + count); // 6

        // 10. Check if any name contains the letter 'e'.
        boolean hasNameWithE = names.stream().anyMatch(name -> name.contains("e"));
        System.out.println("10. anyMatch: " + hasNameWithE); // true

        // 11. Reduce the names into a single comma-separated string.
        Optional<String> reduced = names.stream()
                                        .reduce((name1, name2) -> name1 + ", " + name2);
        reduced.ifPresent(result -> System.out.println("11. reduce: " + result)); // alice, bob, charlie, david, eve, frank
        
        
       
        //Product price pojo
   
  	  List<Order> orders = new ArrayList<>(); // see how it internally works
      // Sample Data
  	  orders.add(new Order("1", List.of(new Product("1",600),new Product("1",700))));
      orders.add(new Order("O1", List.of(new Product("P1", 400), new Product("P2", 200))));
      orders.add(new Order("O2", List.of(new Product("P3", 300), new Product("P4", 200))));
      orders.add(new Order("O3", List.of(new Product("P5", 700))));
      orders.add(new Order("O4", List.of(new Product("P6", 450), new Product("P7", 490))));
      
      //12. filtering on the basis of price >500
      List<Order> collect = orders.stream()
    		  .filter((or -> (or.getProduct().stream()
    						  .anyMatch(product -> product.getProductPrice()>500)))
    				  ).toList();

      System.out.println("12"+collect);   
      

      	
      			orders.stream()
      			.flatMap(order -> order.getProduct().stream())
    		  .mapToDouble(Product::getProductPrice)
    		  .sum();
    }
}