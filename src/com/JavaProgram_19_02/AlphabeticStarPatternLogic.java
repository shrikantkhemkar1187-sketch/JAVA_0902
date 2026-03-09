package com.JavaProgram_19_02;

public class AlphabeticStarPatternLogic {

	public static void alphabeticPatternLogic(int a)
	{
		int alpha = a;	//ASCII number of alphabet char
		
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print((char)(alpha+j)+" ");
			}
			System.out.println();
		}
	}
}
