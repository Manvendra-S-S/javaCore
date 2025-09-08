package test;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterCount {

	public static void main(String[] args) {
		String count = "Count occurances";
		
			Map<Character,Long> map = count.chars().
			mapToObj(c -> (char) c).
			collect(Collectors.groupingBy(
					Function.identity(),
					Collectors.counting()
					));
		
			map.forEach((t, u) -> System.out.println(t+" : "+u));
			
	}
	
}
