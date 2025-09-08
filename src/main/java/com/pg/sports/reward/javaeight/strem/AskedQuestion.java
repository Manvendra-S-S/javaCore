package com.pg.sports.reward.javaeight.strem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class AskedQuestion {

	@FunctionalInterface
	interface Calculator{	
		void sum();
	}
	
	public static void main(String[] args) {
	
		//create a functional interface 
		Calculator cal = () ->{
			System.out.println("Hi");
			};		
			cal.sum();
	
	//from list print square of all the even numbers 
	List<Integer>  al = Arrays.asList(1,2,3,4,5,6);
					List<Integer> list = al.stream().
					filter(v->(v%2==0)).
					map((v)->v*v).
					toList();
					System.out.println(list);
					 
					//	Calculate the sum of all numbers in a list using reduce
					Optional<Integer> reduce = al.stream().reduce((a,b) -> a+b);
					System.out.println("sum"+reduce);
					
					//Find the maximum and minimum numbers in a list using Java 8 Streams.
			        List<Integer> numbers = Arrays.asList(10, 20, 30, 5, 25);

			        int max = numbers.stream().max(Integer::compareTo).orElseThrow();
//			        int max = numbers.stream().max((a, b) -> a - b).orElseThrow();//(a, b) -> a - b will be true only one a>b and result is positive , hence will give max
//			        int max = numbers.stream().max(Comparator.naturalOrder()).orElseThrow();
//			        int max = numbers.stream().reduce(Integer::max).orElseThrow();
//			        int max = numbers.stream().mapToInt(i -> i).max().orElseThrow();
			        int max2 = numbers.stream().max(Integer::compare).get();
			        int min = numbers.stream().min(Integer::compareTo).orElseThrow();
			        System.out.println("max min "+max+" "+min+" max2 "+max2);
					
//			        Count the number of words in a sentence using Java 8 Streams.
			        String sentence = "Java 8 Streams make life easier";
			        Stream<String> stream = Arrays.stream(sentence.split(" "));
			        long count = Arrays.stream(sentence.split(" ")).count();
			        System.out.println("Word count: " + count); // Output: 5
			        
//			        Convert List of Strings to Uppercase
			        List<String> names = Arrays.asList("java", "spring", "hibernate");
			        List<String> list2 = names.stream().map(String::toUpperCase).toList();
			        System.out.println(list2);
			        
//			        Find the First Non-Repeated Character in a String
			        String input = "swiss";
			        IntStream chars = input.chars();
//			        input.chars().mapToObj(c -> (char) c )
			        
//			   	 how to process using min(),max()
//				 Min/Max(Comaparator) workd using given comparator
				 
				  String string = names.stream().min((i1,i2) -> i2.compareTo(i1)).get();
			     System.out.println("Sorted String  cusSort"+string);			        
			     
			     //Mphasis
			     
			     List<Integer> findMostRepeatedKeyAndValue = Arrays.asList( 0,0,1,0,6,3,4);
			        findMostRepeatedKeyAndValue.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
			     .entrySet().stream().min(Map.Entry.comparingByValue()).stream().forEach( v -> {
			    	System.out.println(v.getKey()+" "+v.getValue()); 
			     });
			       
//			       System.out.println(max3.get().toString()+" "+max3);
			     
//			         Group list of strings by length and then by first character
			        
			        List<String> words = Arrays.asList("apple", "bat", "ball", "cat", "car", "dog", "art", "bus", "cart");

			        
			        words.stream().collect(Collectors.groupingBy(
			        		v -> { return v.length();} // return yuo need to mention explicetely with {}
			        		,
			        		Collectors.groupingBy(
			        				v -> {	 return v.charAt(0); }  
			        				)
			        		)).
			        forEach(
			        		(k,v) ->{System.out.println(k+" : "+v);
			        		});
			       
			        Map<Integer, Map<Character, Long>> countMap =
			        	    words.stream()
			        	         .collect(Collectors.groupingBy(
			        	             String::length,
			        	             Collectors.groupingBy(
			        	                 s -> s.charAt(0),
			        	                 Collectors.counting()
			        	             )
			        	         ));
			        	System.out.println(countMap);

			        	
			        	
			        	List<Product2> products = List.of(
			        		    new Product2("Shirt", "Clothing", 1200),
			        		    new Product2("Jeans", "Clothing", 2500),
			        		    new Product2("Laptop", "Electronics", 55000),
			        		    new Product2("Phone", "Electronics", 30000),
			        		    new Product2("T-shirt", "Clothing", 800)
			        		);
//			        	Get product count by category and price range
//			        	 Clothing={Below 2000=2, 2000 and above=1}, Electronics={2000 and above=2}       
			        	products.stream().collect(Collectors.groupingBy( p -> p.category()
			        	 , Collectors.groupingBy( p -> p.price() >2000 ?"than 2000":"below 2000"
			        		 ,Collectors.counting())
			        			)).
				        forEach((k,v) ->{System.out.println(k+" : "+v);});
				       
//			        	Find the most expensive product per category
			        	products.stream().collect(Collectors.groupingBy( p -> p.category
			        	,Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
			        			)).
				        forEach((k,v) ->{System.out.println(k+" : "+v);});
	
//			        	Count frequency of characters in a string
			        	String s = "programming";
			        	Arrays.stream(s.split("")).
			        	collect(Collectors.groupingBy(
			        			Function.identity(),Collectors.counting())).
			        				forEach((k,v) ->{System.out.println(k+" : "+v);});
			        	
//			        	Find the first non-repeating character using Streams
			        	 Arrays.stream(s.split("")).
			        	collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new ,Collectors.counting()))
			        	.entrySet().stream().filter( k -> k.getValue()==1)
			        	.findFirst().ifPresent(System.out::println);

//			        	 filer order where price > 500
//			 	        //Product price pojo
			 	    	  List<Order> orders = new ArrayList<>(); // see how it internally works
//			 	        // Sample Data
			 	    	orders.add(new Order("1", List.of(new Product("1",600),new Product("1",700))));
			 	        orders.add(new Order("O1", List.of(new Product("P1", 400), new Product("P2", 200))));
			 	        orders.add(new Order("O2", List.of(new Product("P3", 300), new Product("P4", 200))));
			 	        orders.add(new Order("O3", List.of(new Product("P5", 700))));
			 	        orders.add(new Order("O4", List.of(new Product("P6", 450), new Product("P7", 510))));		        	 
//			 	       orders.stream().filter( o -> o.getProduct().stream().anyMatch( p -> p.getProductPrice()>500)).forEach(System.out::println);
			 	       
			 	       
			 	       List<Integer> listSumValueOrderByValue = new ArrayList<Integer>(Arrays.asList(2,3,1,1,8,4,5,5,9,6,6,7,7,8,8,8,5));
			 	       			listSumValueOrderByValue.stream()
			 	    		    .collect(Collectors.groupingBy(
			 	    		        t -> t, // key is the number itself
			 	    		        Collectors.summingInt(Integer::intValue) // sum all occurrences
			 	    		    ))
			 	    		    .entrySet().stream()
			 	    		    .sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed())
			 	    		    .forEach(entry -> System.out.println(entry.getKey()+" "+entry.getValue()));
			 	       			
			 	       			
			 	               // 1️⃣ Create List with Dummy Data
			 	               List<Employee> employees = List.of(
			 	                   new Employee("Alice", "IT", "Female"),
			 	                   new Employee("Bob", "IT", "Male"),
			 	                   new Employee("Carol", "IT", "Female"),
			 	                   new Employee("David", "HR", "Male"),
			 	                   new Employee("Eve", "HR", "Female"),
			 	                   new Employee("Frank", "Finance", "Male"),
			 	                   new Employee("Grace", "Finance", "Female"),
			 	                   new Employee("Hank", "Finance", "Male")
			 	               );
			 	               
			 	               employees.stream().collect(Collectors.groupingBy( e -> e.department,Collectors.groupingBy( e -> e.gender , 
			 	            		   Collectors.mapping(Employee::name, Collectors.toList()) // collect names
			 	            		   ) ))
			 	               .forEach((k,v)-> {System.out.println(k+" "+v);} );
			 	               ;
			 	               
			 	    		    

			 	      
	}		
	
	private record Product2(String name, String category, double price) {}
	
	private record Employee(String name, String department, String gender) {}
	
}



