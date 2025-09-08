package com.pg.sports.reward.core.defaultVsProtectedMain;

import com.pg.sports.reward.core.defaultVsProtected.DefaultVsProtected;

public class Main extends DefaultVsProtected{
 public static void main(String[] args) {
	 Main obj = new Main();
	 obj.protectedMethod();
//	 obj.defaultMethod();not visible
 	}
}
