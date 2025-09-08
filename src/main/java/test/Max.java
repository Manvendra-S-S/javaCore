package test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class Max {

	public static void main(String[] args) {
		int[] numbers = {1,5,3,7,9,2};//		Primitive Arrays: Use IntStream, DoubleStream, or LongStream to handle primitive data types.
		System.out.println("Maximum value :: "+IntStream.of(numbers).max().orElseThrow(() -> new RuntimeException("Arrays is empty")));
		System.out.println("Maximum value :: "+Arrays.stream(numbers).max().orElseThrow(() -> new RuntimeException("Arrays is empty")));
		
		Integer[] number = {1,5,3,7,9,2};//		Object Arrays: Use Stream and a Comparator (e.g., Comparator.naturalOrder() for natural ordering).
		System.out.println(Arrays.stream(number).max(Comparator.naturalOrder()).orElseThrow(()-> new RuntimeException("Arrsy is empty")));
		System.out.println(Arrays.stream(number).max((a, b) -> b - a).orElseThrow(()-> new RuntimeException("Arrsy is empty")));
		System.out.println(Arrays.stream(number).max(Comparator.naturalOrder()).orElseThrow(()-> new RuntimeException("Arrsy is empty")));
		
		IntStream.of(numbers).max();
		Arrays.stream(number).max(Comparator.naturalOrder());
//Notes
//		Primitive Arrays: Use IntStream, DoubleStream, or LongStream to handle primitive data types.
//		Object Arrays: Use Stream and a Comparator (e.g., Comparator.naturalOrder() for natural ordering).
//		If you directly use orElseThrow(new RuntimeException("...")), it won't work because it's not a valid function signature.
//		Always use the lambda syntax ()-> or method reference RuntimeException::new to correctly pass a supplier.
	}
}