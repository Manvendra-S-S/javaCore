package com.pg.sports.reward.entity;

import java.util.Comparator;
import java.util.Objects;

public class EmployeeTemp implements Comparable<EmployeeTemp> {

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("EmployeeTemp [id=");
		builder.append(id);
		builder.append(", name=");
		builder.append(name);
		builder.append("]");
		return builder.toString();
	}

	private int id;
	private String name;
	
	public EmployeeTemp(int id, String name) {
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
	public int compareTo(EmployeeTemp o) {
		return this.id - o.id;
	}
	
	public static Comparator<EmployeeTemp> byName= new Comparator<EmployeeTemp>() {
		
		@Override
		public int compare(EmployeeTemp o1, EmployeeTemp o2) {
			return o1.getName().compareTo(o2.getName());
		}
	};

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeTemp other = (EmployeeTemp) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	

	
}
