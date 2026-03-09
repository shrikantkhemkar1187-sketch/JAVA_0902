package com.JavaProgram_19_02;

public class PalindromeString {
	public static void palindromeString(String value) {
		String text = value;
		String reverse = "";
		for(int i=text.length()-1;i>=0;i--) {
			reverse = reverse+text.charAt(i);
		}
		
		if(text.equals(reverse))
		{
			System.out.println(text + " is palindrome String");
		}else
		{
			System.out.println(text + " is not palindrome String");
		}
	}
}
