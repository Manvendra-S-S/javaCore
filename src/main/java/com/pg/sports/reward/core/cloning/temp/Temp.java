package com.pg.sports.reward.core.cloning.temp;

public class Temp {

	static String str = "Ganesh";
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Temp []");
		return builder.toString();
	}

	public static void main(String[] args) {
		Temp t = new Temp();
		System.out.println(str);
		str = returnGanesh();
		System.out.println(str);
		
	}
	
	static String returnGanesh() {
		return "Updated";
	}
	
}
