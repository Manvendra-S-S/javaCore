package com.sports.reward.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamQuestions {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("bob", "charlie", "david", "eve", "alice", "frank");

		// Q1: Filter names where length > 2 and collect to List
//        		names.stream().filter( n -> n.length()>2).forEach(System.out::println);
		// Q2: Sort names in natural order
//        		names.stream().sorted((a,b)->a.compareTo(b)).forEach(System.out::println);
		// Q3: Sort names in descending order
//        		names.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		// Q4: Find min and max name (lexicographically)
//        		names.stream().max(Comparator.naturalOrder()).stream().forEach(System.out::println);
		// Q5: From a list of employees, filter even ID employees and print IDs
		Employee e1 = new Employee(1, "Aman");
		Employee e2 = new Employee(2, "Ama");
		Employee e3 = new Employee(3, "Am");
		Employee e4 = new Employee(4, "A");

		List<Employee> emp = Arrays.asList(e1, e2, e3, e4);
//    	     emp.stream().filter(e -> e.getId()%2==0).forEach(e -> {e.getId();
//    	     System.out.println("Employee id "+e.getId());
//    	     }  ); 
//    	     
		// Q6: Find duplicates from List<Integer>
		List<Integer> lst = Arrays.asList(10, 10, 20, 30, 40, 40, 40, 50);
//    	     HashSet<Integer> set = new HashSet<Integer>();
//    	     lst.stream().filter(e -> !set.add(e)).collect(Collectors.toSet() ).forEach(System.out::println);
		// Q7: Find unique elements from List<Integer>
//    	     lst.stream().filter(e -> Collections.frequency(lst,e)==1).forEach(System.out::println);
		// Q8: Count frequency of each element in a list
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		lst.stream().collect(Collectors.toSet()).forEach(e -> {
//    	    	 System.out.println(e+":"+Collections.frequency(lst, e));
		});

		// Q9: Count frequency of words in a string
		String str = "The more time you give the more hulk youll become !!";
		List<String> al = Arrays.asList(str.split(" "));
		al.stream().collect(Collectors.toSet()).forEach(w -> {
			System.out.print(w + " " + Collections.frequency(al, w));
		});
		System.out.println();
		// Q10: Check if a number is prime using streams

		// Q11: Find square root of first 10 prime numbers
		Stream.iterate(1, i -> i + 1).filter(n -> IntStream.range(2, 10).noneMatch(v -> n % v == 0)).limit(10)
				.forEach(System.out::println);

		// Q12: Sort employees by salary in descending order and get top 3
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
// 	     	em.stream().sorted((a,b) -> (int) (b.getSalary() - a.getSalary())).limit(3).forEach(System.out::println);   ;

		// Q13: Filter orders which have at least one product price > 500
		List<Order> orders = new ArrayList<>(); // see how it internally works
		orders.add(new Order("1", List.of(new Product("1", 600), new Product("1", 700))));
		orders.add(new Order("O1", List.of(new Product("P1", 400), new Product("P2", 200))));
		orders.add(new Order("O2", List.of(new Product("P3", 300), new Product("P4", 200))));
		orders.add(new Order("O3", List.of(new Product("P5", 700))));
		orders.add(new Order("O4", List.of(new Product("P6", 450), new Product("P7", 510))));
		
		orders.stream().filter( o -> o.getProduct().stream().anyMatch( p -> p.getProductPrice()>500)).forEach(System.out::println);
				
		// Q14: Calculate summary statistics on a list (min, max, avg)
		   List<Integer> ls = Arrays.asList(10,10,20,30,40,40,40,5,9);
		   System.out.println(ls.stream().mapToInt(x -> x).summaryStatistics().getMax());
		// Q15: Get 2nd and 3rd elements of a list using skip and limit


		// Q16: Convert list of names to uppercase and join with comma
		   List<String> name = Arrays.asList("bob", "charlie", "david", "eve","alice",  "frank");
		   System.out.println(name.stream().map(n -> n.toUpperCase()).collect(Collectors.joining(",")));

//***********************************************		   
		// Q17: Group employees by age (Map<Integer, List<Employee3>>)
		     List<Employee3> e5 = new ArrayList<Employee3>();
		     e5.add(new Employee3("Chotu", 29));
		     e5.add(new Employee3("Maan", 26));
		     e5.add(new Employee3("Maan", 26));
		     e5.add(new Employee3("Snow", 28));
		     e5.add(new Employee3("Ankit", 24));
		     e5.add(new Employee3("Gupta", 26));
		     e5.add(new Employee3("Akshat", 26));
		     System.out.println(e5.stream().collect(Collectors.groupingBy(e->e.getAge()))  ) ;
		     
		// Q18: Group employees by age but remove duplicates (use Set)
		     System.out.println(e5.stream().collect(Collectors.groupingBy(e->e.getAge(),Collectors.toSet()  ))) ;
		     
		// Q20: Find second smallest element from int[]
		     int[] num = {5,4,2,1,1}; // watch closely elements are repeated here 
			 System.out.println(Arrays.stream(num).distinct().sorted().skip(1).limit(1).findFirst().orElseThrow(IllegalArgumentException::new));
		
		// Q22: Find longest string in a String[]
			    //find the longest string
		     String[] nm =  {"bob", "charlie", "david", "eve","alice",  "frank"};//reusing
		     
		     System.out.println(Arrays.stream(nm).max(Comparator.naturalOrder()));
			 
		// Q23: Flatten a List<List<String>> using flatMap
		     List<List<String>> flatMapUseCase = Arrays.asList(
		    		    Arrays.asList("A", "B"),
		    		    Arrays.asList("C", "D")
		    		);
		     flatMapUseCase.stream().flatMap(List::stream).forEach(System.out::print);
		     
		     
		// Q24: Use Optional with orElseThrow (e.g., age check)
		     Integer orElseThrow = Optional.of(18).filter( a -> a >= 9).orElseThrow();
		     
//Interview
//		   Q25
		     
//		     Employee : id ,name, department , salary
//				List<Employee> emp =  whose salary > 15000 and department they belong in reverse of salary order 
//				map<daparetment,List<emp>>

		     Map<String, List<Employee4>> groupedByDepartment = Employee4.getEmployees().stream()
		    		    .filter(e -> e.getSalary() > 25000)
		    		    .sorted((a, b) -> Integer.compare(b.getSalary(), a.getSalary()))
		    		    .collect(Collectors.groupingBy(Employee4::getDepartment));
		     Set<Entry<String, List<Employee4>>> entrySet = groupedByDepartment.entrySet();
		    		    for (Entry<String, List<Employee4>> entry : entrySet) {
							System.out.println(entry.getKey()+" "+entry.getValue());
						}
	}

	public static boolean isPrime(int n) {
		return n > 1 && IntStream.range(2, n).noneMatch(m -> n % m == 0);
	}
}
