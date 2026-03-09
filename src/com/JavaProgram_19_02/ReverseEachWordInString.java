package com.JavaProgram_19_02;

public class ReverseEachWordInString {

	//using two for loop, reverse each word in string 
	public static void reverseEachWordInString(String a) {
		String abc = a;
		String pqr[] =abc.split("");
		String revString = "";
		
		for(int i=0;i<pqr.length;i++)
		{
			String revWords = pqr[i];	//IMP step, it stores the all words, where i is the word position,
						
			for(int j=revWords.length()-1;i>=0;j--)
			{
				revString = revString + revWords.charAt(j);
			}
			revString += " ";
		}
		System.out.println(revString);
	}
	//using for each loop, reverse each word in string
	public static void reverseEachWordInStringUsingForEach(String a) {
		String abc = a;
		String pqr[] = abc.split(" ");
		String revString = "";
		
		for(String word: pqr)
		{
			String revWord = "";
			
			for(int i=word.length()-1;i>=0;i--)
			{
				revWord += word.charAt(i);
			}
			revString += revWord+" ";
		}
		System.out.println(revString);
	}
	
}

