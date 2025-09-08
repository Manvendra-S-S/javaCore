package com.pg.sports.reward.recursion;

import java.util.ArrayList;

//output : AMAN NEHA ANKIT TARUN , last letter of firts name should be first letter of next name
public class BackTrackingViaNameList {
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("TARUN");
		al.add("TINA");
		al.add("NEHA");
		al.add("TUSHAR");
		al.add("ANKIT");
		al.add("AMIT");

	
	
		ArrayList<String> org = new ArrayList<String>(al);
		ArrayList<String> ans = new ArrayList<String>();
		int k =0;
		while(k<org.size()){
			ans.add(al.remove(k));
			System.out.println("starting for " + ans.toString());
			ans = find(al,ans,org.size());
			if (ans.size() == org.size()) {
				System.out.println("eligible combinations \n" + ans.toString() + "\n");
			}
			ans.clear();
			al.clear();
			al = (ArrayList<String>) org.clone();
			k++;
		}
	}

	private static ArrayList<String> find(ArrayList<String> al, ArrayList<String> ans, int target) {
		if (ans.size() ==target) {		
			return ans;
		}
			String lastE = ans.get(ans.size() - 1);
			int length = lastE.length();
			String nextV = "";
			boolean flag = false;
			for (String v : al) {
				if ((v.charAt(0) + "").equalsIgnoreCase(lastE.charAt(length - 1) + "")) {
//					System.out.println(v.charAt(0) + "" + " " + lastE.charAt(length - 1) + ""+"true");
					nextV = v;
				}
				if (!nextV.isEmpty()) {
//					System.out.println("and"+ans.toString() + ":before: al" + al.toString());
					break;
				}			
			}
			if(nextV.isEmpty()) {
				System.out.println("Returning midway as no more combination available");
				return al;
			}
			ans.add(nextV);
			al.remove(nextV);
//			System.out.println(ans.toString() + ":after:" + al.toString());
			find(al, ans, target);
		return ans;
	}
}
