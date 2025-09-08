package com.pg.sports.reward.java8.stream;

import java.util.ArrayList;
import java.util.List;

public class StreamDemo {

	public static void main(String[] args) {
		List<Integer> arlist = new ArrayList<Integer>();
		arlist.add(20);
		arlist.add(22);
		arlist.add(16);
		arlist.add(11);
		arlist.stream().filter(i -> i%2==0).forEach(x -> System.out.println("Even "+x));
		
		arlist.stream().map(i -> i*i).forEach(x -> System.out.println("Even "+x));
		
	}
}
