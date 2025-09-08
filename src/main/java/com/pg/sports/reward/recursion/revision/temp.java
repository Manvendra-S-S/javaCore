package com.pg.sports.reward.recursion.revision;

import java.util.Arrays;

import org.springframework.beans.Mergeable;

class temp {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (m == 0)
            nums1[0] = nums2[0];
        
        int low = m;
        int high = m + n;

        int i = 0;
        if (n > 0 && m>0)  {
            while (!(i < nums1.length  && nums1[i] == 0 ) ) {
                i++;
            }
            int left = 0;
            int right = 0;
            int mid = i + 1;
            while (right <= nums2.length && nums1[left] != 0) {
                if (nums1[left] <= nums2[right]) {
                    left++;
                } else {
                    int temp = nums1[left];
                    nums1[left] = nums2[right];
                    nums2[right] = temp;
                    left++;
                }
            }
            int r = 0;
            System.out.println(Arrays.toString(nums2));
             while (r < n) {
                nums1[left] = nums2[r];
                left =left+1;
                r =r+1;
                System.out.println(left +" "+r+" "+nums2.length);
            }
           
        }
        System.out.println(Arrays.toString(nums1));
    }
    public static void main(String[] args) {
    	merge(new int[] {1,2,3,0,0,0}, 3, new int[] {2,5,6}, 3);
    	System.out.println();
	}
}
