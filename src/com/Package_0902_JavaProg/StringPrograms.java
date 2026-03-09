package com.Package_0902_JavaProg;

public class StringPrograms {

	public static void main(String[] args) {
		System.out.println("Main method started.");
		System.out.println();
		//reverse string using for loop
		StringPrograms.reverseChar("shrikant");
		System.out.println();
		//reverse string using StringBuffer
		StringPrograms.reverseStringBuffer("khemkar");
		//reverse string using StringBuilder
		StringPrograms.reverseStringBuilder("Java");
		//Vowels only
		StringPrograms.vowelsOnly("selenium");
		
		
		
		
		
		
		
		
		
		
		System.out.println();
		System.out.println();
		System.out.println("Main method ended.");

		
	}
	
	static void reverseChar(String value)	
	{
		String a = value;
		for(int i = a.length()-1;i>=0;i--)
		{
			System.out.print(a.charAt(i));
		}
		
	}
	
	static void reverseStringBuffer(String value)
	{
		String a = value;
		StringBuffer sb = new StringBuffer(a);
		System.out.println(sb.reverse());
		
	}
	
	static void reverseStringBuilder(String value)
	{
		String a = value;
		StringBuilder sb = new StringBuilder(a);
		StringBuilder text = sb.reverse();
		System.out.println(text);
	}
	
	static void vowelsOnly(String value)
	{
		String a = value;
		char [] abc = a.toCharArray();
		for(int i=0;i<abc.length;i++)
		{
			
			if(abc[i] == 'a'|| abc[i] =='e'||abc[i] == 'i'||abc[i]=='o'||abc[i]=='u')
			{
				System.out.print(abc[i]);
			}
		}
	}

}
