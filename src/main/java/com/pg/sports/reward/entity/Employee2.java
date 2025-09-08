package com.pg.sports.reward.entity;

import org.apache.logging.log4j.util.PropertySource.Comparator;

public class Employee2 implements Comparable<Employee2> {

	private static final Object Employee2 = null;
	private int id;
	private String name;
	
	public Employee2(int id, String name) {
		this.id = id;
		this.name = name;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Employee [id=");
		builder.append(id);
		builder.append(", name=");
		builder.append(name);
		builder.append("]");
		return builder.toString();
	}

	@Override
	public int compareTo(Employee2 o) {		
		return  o.id - this.id;
	}
	
	public static  java.util.Comparator<Employee2> sortByName = new java.util.Comparator<Employee2>() {
		
		@Override
		public int compare(Employee2 o1, Employee2 o2) {
				return 	o1.name.compareTo(o2.getName());
		}
	};
	
	public static java.util.Comparator<Employee2> sortByNameDesc = new java.util.Comparator<Employee2>() {
		
		@Override
		public int compare(Employee2 o1, Employee2 o2) {
			return o2.getName().compareTo(o1.getName());
		}
	};
	

@Override
public boolean equals(Object obj) {
		if(obj == null || obj.getClass() != getClass())
				return false;
		
		if(this == obj) return true;
		
		Employee2 emp =(Employee2) obj;
		if(emp.getId() == this.getId())
			return true ;
		
		return false ;
}
	
	@Override
	public int hashCode() {
		return this.id;
	}
	
}
