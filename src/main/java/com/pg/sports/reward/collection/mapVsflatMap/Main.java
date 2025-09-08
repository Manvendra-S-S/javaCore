package com.pg.sports.reward.collection.mapVsflatMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {
	
	public static void main(String[] args) {
		List<String> citiesWorkedin = new ArrayList<String>();
		citiesWorkedin.add("Mumbai");
		citiesWorkedin.add("Chennai");
		citiesWorkedin.add("Gurgaon");
		citiesWorkedin.add("Noida");
		citiesWorkedin.add("Hyderabad");
		Employee e1 = new Employee(1, "Maan", citiesWorkedin);
		
		List<String> citiesWorkedin2 = new ArrayList<String>();
		citiesWorkedin.add("Gazipur");
		citiesWorkedin.add("Chennai");
		citiesWorkedin.add("UK");
		Employee e2 = new Employee(2, "Sunny", citiesWorkedin2);
		
		List<String> citiesWorkedin3 = new ArrayList<String>();
		citiesWorkedin.add("Mumbai");
		citiesWorkedin.add("Chennai");
		citiesWorkedin.add("Gurgaon");
		Employee e3 = new Employee(3, "Chotu", citiesWorkedin3);
		
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(e1);
		employees.add(e2);
		employees.add(e3);
		
		employees.stream().map(e -> e.getId()).forEach(System.out::println);
		//map here applies function on each element , takes each element of stream and return value into new stream .
		
		//How flat map work -- Map + flat operation 
		//for eg :  give me consolidated list of cities where employees have worked in 	
		Set<String>  cities2 = employees.stream().flatMap(e -> e.getCitiesWorkedin().stream()).collect(Collectors.toSet());
		System.out.println("Cities ::"+cities2);
	
		//Map 								vs 		flatMap
//		returns single value						returns stream() of value , is a combination of map and flat operation 
//		used for transformation only			but flatMap() is used for both transformation and flattening   			
		
//		internally flatmap flattens those values in single stream and remove duplicates by set()
	}
}
