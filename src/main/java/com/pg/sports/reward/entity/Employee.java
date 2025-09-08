package com.pg.sports.reward.entity;

public class Employee implements Comparable<Employee> {

	private int id;
	private String name;
	
	public Employee(int id, String name) {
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
	public int compareTo(Employee o) {
		return this.id - o.id;
	}
	
	//enhancement to employee class , anonymous class as semicolon at the end 
	public static java.util.Comparator<Employee> nameComparator = new java.util.Comparator<Employee>() {
		@Override
		public int compare(Employee o1, Employee o2) {
			return o1.getName().compareTo(o2.getName());
		}
	};
	
	@Override
	public boolean equals(Object obj) {
			if(obj == null || getClass() !=obj.getClass())
			{
				return false;
			}
			if (this == obj) // if we create Employee e2 = e1 ; then e2 is pointing to same reference , hence they are bound to be same  
				return true ;		
			Employee e = (Employee)obj;
			return (this.getId() == e.getId());	
	}
	
	@Override
	public int hashCode() {
		return this.id;
	}
	
}
