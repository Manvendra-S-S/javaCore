package com.pg.sports.reward.collection;

public class Test {

	public static void main(String[] args) {
		int[] ar= {2,6,5,8,3,4}; //leader values : having no values greater on the right side : 8,4 
						// having no values greater on the left side :  2,6,8
						//8,2,5,6,3,4  -> 8 , 6 , 4, 
			boolean flag ;
			//Approach 2
			int leader = ar[0];
			System.out.print(leader); //2
			for(int i =1 ;i<ar.length;i++)
			{
				if(ar[i]>leader)
				{
					System.out.print(","+ar[i]);
					leader = ar[i];
				}
			}
			
			
			//Approach 1
//			for(int i = 0;i < ar.length-1;i++) {
//				flag = true;
//				for(int j=i+1;j<ar.length;j++)
//				{
//					if(ar[j]>ar[i])
//					{
//						flag = false;
//						break;
//					}
//				}
//				if(flag)
//					System.out.print(ar[i]+",");
//			}
//			System.out.println(ar[ar.length-1]);
	}
}
