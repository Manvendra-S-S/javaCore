package test;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UniqueCharacter {

	
	public static void main(String[] args) {
		String unique = "Print unique values";
		Map<Character, Long> collect = unique.chars() // converting to IntStream of ascii values
				.mapToObj(c -> (char) c) // converting to characters
				.collect(Collectors.groupingBy( // collecting post group by certain criteria
						Function.identity(), // group by character itself
						Collectors.counting() // count the character count
				));

		collect.forEach((c, v) -> {
			if (v == 1) 
				System.out.println(c+"::"+v);
		});
	}
}
