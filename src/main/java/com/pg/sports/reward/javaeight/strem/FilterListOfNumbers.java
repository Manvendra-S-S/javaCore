package com.pg.sports.reward.javaeight.strem;

import java.util.List;

public class FilterListOfNumbers {

	public static void main(String[] args) {
		
		List<Integer> numbers = List.of(11,66,43,21,54,99,37);						
											List<Integer> list = numbers.stream()
											.filter(n -> n > 50)
											.toList();
											list.forEach(System.out::println);
	}
}
