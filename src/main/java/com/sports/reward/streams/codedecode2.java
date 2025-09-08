package com.sports.reward.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class codedecode2 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("bob", "charlie", "david", "eve","alice",  "frank");
////        how to process elements using collect ?
//        List<String> list = names.stream().filter((v) -> v.length()>2).collect(Collectors.toList());
////        list.forEach((v)->System.out.println(v));
       List<String> list = names.stream().filter(s -> s.length() >2).toList();
       
       
       //reduce can be used to take out the sum of the stream 
       List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
       int sum = nums.stream()
                     .reduce(0, (a, b) -> a + b);
       System.out.println(sum);
//        
////        how to process elements using sorted() ?
//        System.out.println("Sort a stream");
//        names.stream().sorted().forEach((v)->System.out.print(v+" "));	
        names.stream().sorted().forEach(v->System.out.println(v));
//        System.out.println("Sort a stream using comparator in descending order ::");
names.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
names.stream().sorted((a,b) ->b.compareTo(a)).forEach(System.out::println);     
	//	   	 how to process using min(),max()
////		 Min/Max(Comaparator) workd using given comparator
//		 
//        System.out.println(" \n\n processing using  min/max ");
		  String min = names.stream().min((i1,i2) -> i1.compareTo(i2)).get();
	     System.out.println(" min "+min);
//	     
//	     String max = names.stream().max((i1,i2) -> i1.compareTo(i2)).get();
//	     System.out.println(" max "+max+"\n");
//	     
//	     //Intermediate operations (e.g., map(), filter()) in Stream API are lazy.
////	     They do not execute immediately but wait for a terminal operation (collect(), forEach(), etc.) to trigger execution.
//	     
//	     List<Integer> id = Arrays.asList(1,2,3,4);
//	     	     
	     Employee e1 = new Employee(1,"Aman");
	     Employee e2 = new Employee(2,"Ama");
	     Employee e3 = new Employee(3,"Am");
	     Employee e4 = new Employee(4,"A");
	     List<Employee> emp = Arrays.asList(e1,e2,e3,e4);
//	   
//	     emp.stream().filter(e ->e.getId()%2==0).map(e -> {
//	    	 e.printName();
//	    	 return e.getId();  //this return will be processed by forEach loop otherwise  no return compile error
//	     }).forEach(System.out::println);
//	    
////	     or
//	     
	     emp.stream().filter(e ->e.getId()%2==0).map(Employee::getId).forEach(System.out::println);
	     emp.stream().filter(e ->e.getId()%2==0).forEach(System.out::println);
//	     
//	     System.out.println(":::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::;;;;");
////	     when we want count and value both then only we use collect(collectors.groupBy(function.identify,collectors.counting()))
//	     	     Find the duplicates in the list
	     List<Integer> lst = Arrays.asList(10,10,20,30,40,40,40,50);
	     System.out.println("original list ::"+lst);
	     Set<Integer> set = new HashSet<>();
//	duplicate
	     lst.stream().filter( v -> !set.add(v)).collect(Collectors.toSet()).forEach(System.out::println);
//	 unique
	     lst.stream().filter(v -> Collections.frequency(lst, v)==1 ).forEach(System.out::println);
//	     count frequency
	      lst.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).forEach((k,v)->{
	    	  System.out.println(k+":"+v);
	      });
	      
//	    		  forEach((k,v)->{
//	    	  System.out.println(k+":"+v);
//	      });
//
////	     or in for each on first argument no parenthiesis required and on second either () or {}  never both
//	     lst.stream().filter(v -> Collections.frequency(lst, v)==1).collect(Collectors.toSet()).forEach
//	     ( v->{
//	    			 System.out.println(v+" "+v);
//	    			 }
//	    		 );
//	     System.out.println(":::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::;;;;");     
//	     //map and set interface interact here 
//	     //	     limit vs skip
//	     System.out.println("limiting till 2 values");
//	     lst.stream().limit(2).forEach(System.out::println);
//	     System.out.println("skipping till 2 values");
//	     lst.stream().skip(2).forEach(System.out::println);
// //********Trick  for printing
///// count the number of occurances of word in given string , print key value both
	     String str = "The more time you give the more hulk youll become !!";
	     	List<String> asList = Arrays.asList(str.split(" "));
	     	 asList.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).forEach((k,v)->{
		    	  System.out.println(k+":"+v);
		    	  });
	     	
//	     	
//    //prime number 
//	     	int n =11;
//	     	boolean noneMatch = IntStream.range(2,n).noneMatch(m -> n%m==0);
//	     	System.out.println("primeNumber::"+noneMatch);
//	     	
//	     	//range(inclusive,exclusive)
////	     	An equivalent sequence of increasing values can be produced sequentially using a for loop as follows: 
////	     	     for (int i = startInclusive; i < endExclusive ; i++) { ... }
//
//
//	     	
//	   //peek()  mainly used for debugging purpose which we are using 
////	     	squareRoot of first10 prime number
//	     	List<Double> list2 = Stream.iterate(1, i ->i+1 )//infinite loop
//	     			.filter(codedecode2::isPrime)  //reusing isPrimeCode
//	     			.peek(System.out::println) // checking which number we are operating 
//	     			.map(Math::sqrt) //squaring
//	     			.limit(10) //terminating 
//	     			.toList();
//	     	
	    //given an employee list , sort employees based on their salaries in desc and show top 3 
	     	List<Employee2> em = new ArrayList<Employee2>();
	     	em.add(new Employee2(1, 100));
	     	em.add(new Employee2(2, 200));
	     	em.add(new Employee2(3, 300));
	     	em.add(new Employee2(4, 400));
	     	em.add(new Employee2(5, 500));
	     	em.add(new Employee2(6, 600));
	     	em.add(new Employee2(7, 700));
	     	em.add(new Employee2(8, 800));
	     	em.add(new Employee2(9, 900));
//	     	
	     	 
	     	 em.stream().sorted((i,j) -> (int)(j.getSalary()-i.getSalary())).limit(3).forEach(System.out::println);
	     	 
//	     	List<Employee2> collect4 = em.stream().sorted((a,b)-> (int)( b.getSalary() - a.getSalary() ) ).limit(3).collect(Collectors.toList());
//	     	System.out.println(collect4.toString());
//	     	
////	     	filer order where price > 500
//	        //Product price pojo
	    	  List<Order> orders = new ArrayList<>(); // see how it internally works
//	        // Sample Data
	    	orders.add(new Order("1", List.of(new Product("1",600),new Product("1",700))));
	        orders.add(new Order("O1", List.of(new Product("P1", 400), new Product("P2", 200))));
	        orders.add(new Order("O2", List.of(new Product("P3", 300), new Product("P4", 200))));
	        orders.add(new Order("O3", List.of(new Product("P5", 700))));
	        orders.add(new Order("O4", List.of(new Product("P6", 450), new Product("P7", 510))));
	        //********Trick of using anyMatch 
	        orders.stream()
	        .filter(pl -> pl.getProduct().stream()
	        		.anyMatch( p -> p.getProductPrice()>500));
//	        orders.stream().filter( pl -> (pl.getProduct().stream().
//	        		anyMatch( p -> p.getProductPrice()>500 )) ).forEach( t -> { //we cannot use filter cause :
//////	  		      filter() returns a Stream<Product>, which isn't a boolean (causing the error).
//////	  		      anyMatch() returns true if any product meets the condition, making it valid for 
//////	  	        outer filter().
//	        			System.out.println(t.toString());
//	        		});
	        		
	        //********Trick of using anyMatch 
//	        //12. filtering on the basis of price >500
	      List<Order> orderList =   orders.stream().
	        filter(o -> (o.getProduct().stream()
	        		.anyMatch(p -> p.getProductPrice()>500))) //we cannot use filter cause :
//		      filter() returns a Stream<Product>, which isn't a boolean (causing the error).
//		      anyMatch() returns true if any product meets the condition, making it valid for 
//	        outer filter().
	        .toList();
//
//	      
//	      System.out.println("orderList::");
//	      orderList.forEach(System.out::println);
//	      
//	      //FOr all the calculation summaryStatics() Max min average sum count  all of list in one step 
//	      //since all the statics are numeric in nature mapToInt is used 
		     List<Integer> ls = Arrays.asList(10,10,20,30,40,40,40,5,9);
//		     System.out.println(ls.stream().mapToInt(x -> x).summaryStatistics().getMax());
//		     System.out.println(ls.stream().mapToInt(x -> x).summaryStatistics().getMin());
//		     System.out.println(ls.stream().mapToDouble(x -> x).summaryStatistics().getAverage());
////		     suppose you want just 2nd , 3rd youngest employee of list
		     ls.stream().skip(1).limit(2).findFirst().ifPresent(System.out::println);
//		     
//		  //convert the string to uppercase and join then using , 
//		   //as we need to perform some action on each object blindly use map
//		     List<String> name = Arrays.asList("bob", "charlie", "david", "eve","alice",  "frank");
//
//		     String collect5 = name.stream().map(x -> x.toUpperCase()).collect(Collectors.joining(", "));
//		     System.out.println(collect5);
//		     
		     //grouping by  internally Function<T,K> where T - Type of object in stream return, K are in the 'group names' or 'group keys'
//		     will return Map<K,Collection<T>> -- works similar to group by of sqln
		     //group employees by age
		     List<Employee3> e5 = new ArrayList<Employee3>();
		     e5.add(new Employee3("Chotu", 29));
		     e5.add(new Employee3("Maan", 26));
		     e5.add(new Employee3("Maan", 26));
		     e5.add(new Employee3("Snow", 28));
		     e5.add(new Employee3("Ankit", 24));
		     e5.add(new Employee3("Gupta", 26));
		     e5.add(new Employee3("Akshat", 26));
		     Map<Integer, List<Employee3>> collect6 = e5.stream().collect(Collectors.groupingBy(e->e.getAge() /*, by default collects in list*/  ) );
		     //Collectors.groupingBy(e->e.getAge() is classifier statement and by default  returns/collects in list of elements we can change also to set etc 
		     System.out.println(collect6.toString());
//		    I donot want repeated names such as Maan with twice value to be considered diff name ? override() equals() method for name and collect in set
		     Map<Object, Set<Employee3>> collect8 = e5.stream().collect(Collectors.groupingBy(e->e.getAge(),Collectors.toSet()  )     ); 
		     System.out.println(collect8.toString());
//		     Collectors.groupingBy(e->e.getAge() is classifier statement and by default retuens list of elements we can change also to set etc 
		    
		   //now we can also sort using group by  
//			    Map<Object, Set<Employee3>> collect9 = e5.stream().collect(Collectors.groupingBy(e->e.getAge(),TreeMap::new,Collectors.toSet()  )     );
//			     System.out.println(collect9.toString());
			     
		     //find the second smallest element in an array
			     int[] num = {5,4,2,1,1}; // watch closely elements are repeated here 
			     int[] num2 = {5,1};
			     
			     //**sweet and short way
			     Arrays.stream(num).distinct().sorted().skip(1).limit(1).forEach(System.out::println);
			     //for exception handling you can use below as well
			     //**trick rarely asked 
//			     int _2ndsmallest = Arrays.stream(num).distinct().sorted().skip(1).limit(1).findFirst().orElseThrow(IllegalArgumentException::new);
//			     System.out.println(_2ndsmallest);
			     
			     // write a code to find the common elements b/w them
			     Arrays.stream(num).filter(c -> Arrays.stream(num2).anyMatch( d -> d==c)).forEach(v -> {
			    	 System.out.println("Common value :"+v); 
			     });
			     
			     //find the longest string
			     String[] nme =  {"bob", "charlie", "david", "eve","alice",  "frank"};//reusing
			     Arrays.stream(nme).mapToInt( v -> v.length()).max();
			     int longest = Arrays.stream(nme).mapToInt( nm -> nm.length()).max().orElse(0);
			     System.out.println(longest);
			     
			     List<List<String>> flatMapUseCase = Arrays.asList(
			    		    Arrays.asList("A", "B"),
			    		    Arrays.asList("C", "D")
			    		);

			    		List<String> flatList = flatMapUseCase.stream()
			    		    .flatMap( l -> l.stream() )
			    		    .collect(Collectors.toList());

			    		System.out.println(flatList); // Output: [A, B, C, D]

			     
//			     exception usecases
//			     You can call orElseThrow() on any Optional<T>, not just on findFirst() — as long as you want to throw if the value is missing.
			     int age = Optional.of(28)
			    		    .filter(a -> a >= 18)
			    		    .orElseThrow(() -> new IllegalArgumentException("Underage"));

			     //reverse arrayInplace without taking second array
			     System.out.println("Original Array ::"+Arrays.toString(num));
			     IntStream.range(0,(num.length-1)).forEach(i -> {
			    	 int tmp = num[i];
			    	 num[i] = num[num.length -1 -i];
			    	 num[num.length -1 -i]= tmp ;
			     });
			     System.out.println("Reversed array ::"+Arrays.toString(num));
			     

   
    }
    
    public static boolean isPrime(int n) {
    	return n>1 && IntStream.range(2,n).noneMatch(m -> n%m==0);
    }
    
}