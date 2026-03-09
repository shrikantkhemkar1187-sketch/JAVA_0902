package com.JavaProgram_19_02;

public class CountTheWordsInString {

	public static void countTheWordsInString(String a)
	{
		String abc = a;
		int count = 1;
		for(int i=0;i<abc.length()-1;i++)
		{
			if((abc.charAt(i)==' ')&&(abc.charAt(+1)!=' ')) {
				count++;
			}
		}
		System.out.println("Total words in String are:  "+count);
	}
}
