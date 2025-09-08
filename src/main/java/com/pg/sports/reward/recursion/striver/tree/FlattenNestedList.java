package com.pg.sports.reward.recursion.striver.tree;
import java.util.*;

public class FlattenNestedList {

    /**
     * ❓ QUESTION:
     * Given a nested list of integers and lists, flatten it into a single list of integers in order.
     * 
     * ✅ Example Input:
     * [1, [2, 3], [4, [5, 6, [7]]], 8, [[9, 10]]]
     * 
     * ✅ Output:
     * [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
     * 
     * Write the logic in flattenList().
     */
	static List<Integer> al = new ArrayList<Integer>();
    public static List<Integer> flattenList(List<Object> nestedList) {   	
    	for(Object o:nestedList) {
    		if(o instanceof Integer) {
    			int int1 = (Integer)o;
				al.add(int1);
    		}    		
			else
				flattenList((List<Object>)o);
		}
    	return al;
    }

    public static void main(String[] args) {
        // Construct nested input: [1, [2, 3], [4, [5, 6, [7]]], 8, [[9, 10]]]
        List<Object> input = new ArrayList<>();
        input.add(1);
        input.add(Arrays.asList(2, 3));
        input.add(Arrays.asList(4, Arrays.asList(5, 6, Arrays.asList(7))));
        input.add(8);
        input.add(Arrays.asList(Arrays.asList(9, 10)));
        System.out.println(input);
        List<Integer> result = flattenList(input);
        System.out.println("Flattened Output: " + al);
    }
}
