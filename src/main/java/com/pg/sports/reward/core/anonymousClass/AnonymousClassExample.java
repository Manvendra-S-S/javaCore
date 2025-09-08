package com.pg.sports.reward.core.anonymousClass;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AnonymousClassExample {
	public static void main(String[] args) {
//	1) 1st anonymous class , you're creating an anonymous subclass of Thread.
Thread t = new Thread() {
			public void run() {
				for (int i = 0; i <3; i++) {
					System.out.println("anonymous class");
				}
			};
		};
	
		t.start();
		
		List<Student> student = Arrays.asList(
				new Student("c",3),
				new Student("b",2),
				new Student("a",1)
				);
//		1) 2st anonymous class
	Collections.sort(student,new Comparator<Student>() {
		@Override
		public int compare(Student o1, Student o2) {
				
			return o1.getName().compareTo(o2.getName());
		}});
	
	System.out.println(student.toString());
	
	}
}
