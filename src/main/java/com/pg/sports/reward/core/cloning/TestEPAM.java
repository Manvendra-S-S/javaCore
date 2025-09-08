package com.pg.sports.reward.core.cloning;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class TestEPAM {


	    public static void main(String[] args) {
	    	int [] ar ={4,7,1,0,2,5,0,8,0,0};
//	    	{4,7,1,2,0,5,0,8,0,0};
//	    	{4,7,1,2,5,0,0,8,0,0};
//	    	{4,7,1,2,5,8,0,0,0,0};
	    	int zero =0;
	    	boolean flag = false;
	    		    	for(int i=0 ; i <ar.length ;i++)
	    		    	{
	    		    		if(ar[i]!=0 && flag)
	    		    		{
	    		    			System.out.println(flag +" "+ar[i]+" "+ar[zero]);
	    		    		int temp = ar[i];
	    		    		ar[i] = ar[zero];
	    		    		ar[zero]=temp;
	    		    			flag = false;
	    		    		}
	    		    		if(ar[i]==0 && !flag  ) {
	    		    			System.out.println("got zero"+ar[i]+" "+ar[zero]);
	    		    			flag =true;
	    		    			zero = i ;
	    		    		}
	    		    	}
	    		    	System.out.println(Arrays.toString(ar));
	    }
}
