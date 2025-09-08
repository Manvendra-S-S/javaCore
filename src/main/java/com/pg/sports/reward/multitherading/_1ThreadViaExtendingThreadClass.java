package com.pg.sports.reward.multitherading;

import java.util.Iterator;

public class _1ThreadViaExtendingThreadClass  extends Thread{
	@Override
	public void run() {
		for(int i=0 ; i <10 ;i++)
		{
			System.out.println(this.getName()+" "+ i);
		}
	}
	public static void main(String[] args) {
		_1ThreadViaExtendingThreadClass one = new _1ThreadViaExtendingThreadClass();
		_1ThreadViaExtendingThreadClass two = new _1ThreadViaExtendingThreadClass();
		one.start();
		two.start();
	}
	
}
