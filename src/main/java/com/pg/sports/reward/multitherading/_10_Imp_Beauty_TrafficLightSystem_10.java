package com.pg.sports.reward.multitherading;

public class _10_Imp_Beauty_TrafficLightSystem_10 {
	final static String[] lights = {"Red","Yellow","green"};
	final static long[] duration = {5000,2000,3000};
	public static void main(String[] args) {
		Thread thread = new Thread( () -> {	
			while(true) {
				for(int i=0 ; i < lights.length ;i++)
				{
					System.out.println(lights[i]);
					try {
						Thread.sleep(duration[i]);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		});		
		thread.start();
	}
}
