package com.pg.sports.reward.recursion;

import java.util.Map;
import java.util.TreeMap;

/**
 * 1297. Maximum Number of Occurrences of a Substring
 * Given a string s and integers maxLetters, minSize, and maxSize,
 * find the maximum number of occurrences of any substring under these constraints:
 *   • The substring’s length is between minSize and maxSize (inclusive).
 *   • The substring contains at most maxLetters unique characters.
 * Return the maximum occurrence count of any valid substring.
 *
 * Example:
 * Input: s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
 * Output: 2
 * Explanation: The substring "aab" appears twice and meets the criteria.
 *
 * Constraints:
 *   • 1 <= s.length <= 10^5
 *   • 1 <= maxLetters <= 26
 *   • 1 <= minSize <= maxSize <= min(26, s.length())
 *   • s consists of lowercase English letters.
 *
 * (Full description from LeetCode)
 *   :contentReference[oaicite:1]{index=1}
 */
public class MaxOccurrencesSubstring {

    public static void main(String[] args) {
        // Sample Test Case
        String s = "aababcaab";
        int maxLetters = 2;
        int minSize = 3;
        int maxSize = 4;

        Solution solution = new Solution();
        int result = solution.maxFreq(s, maxLetters, minSize, maxSize);
        System.out.println("Result: " + result);
        // Expected: 2
    }

    static class Solution {
    	Map<String ,Integer> map = new TreeMap<>();
    	int max = 0;
        public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {        	

        	while(minSize <=maxSize ) {
        		check( s,  maxLetters , minSize   );
        		minSize++;
        	}
        	 return max;        
        }

		private void check(String s, int maxLetters ,int size   ) {
			for(int i = 0;i<=s.length()-size;i++){
                String substring = s.substring(i,i+size);           
                if(substring.chars().distinct().count() <= maxLetters) {
               	 map.put(substring,map.getOrDefault(substring,0)+1);
               	 max = Math.max(max,map.get(substring));
                }
           }
		}
    }
}

