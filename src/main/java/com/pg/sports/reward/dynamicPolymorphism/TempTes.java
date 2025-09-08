package com.pg.sports.reward.dynamicPolymorphism;

import java.util.Iterator;

public class TempTes {
	public static void main(String[] args) {
		String s = "abcpqrstuv";
		String l = "defgh";

		if (s.length() > l.length()) {
			for (int i = 0; i < s.length(); i++) {
				System.out.print(s.charAt(i) + "" + l.charAt(i));
			}
			System.out.println(l.substring(s.length()));
		}
	}
}
