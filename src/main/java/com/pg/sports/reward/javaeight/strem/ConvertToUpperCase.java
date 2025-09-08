package com.pg.sports.reward.javaeight.strem;

import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUpperCase {
	public static void main(String[] args) {
		
		List<String> names = List.of("Maan","Singh","Aman");
			
		names.stream()
		.map(String::toUpperCase)
		.collect(Collectors.toList());  //difference b/w collectors and collect 
		
	}
}
