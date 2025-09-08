package com.pg.sports.reward.core.anonymousClass;

public class Student {
	String name ;
	int marks;
	public String getName() {
		return name;
	}
	public   Student(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Student [name=");
		builder.append(name);
		builder.append(", marks=");
		builder.append(marks);
		builder.append("]");
		return builder.toString();
	}
	
	
	
}
