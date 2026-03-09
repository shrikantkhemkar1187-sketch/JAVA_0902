package com.JavaProgram_19_02;

public class ReverseString {

	public static void reverseString(String value) {
		String text = value;
		String reverse = "";
		for(int i=text.length()-1;i>=0;i--) {
			reverse = reverse + text.charAt(i);
		}
		System.out.println("Reverse string is: "+reverse);
	}
	
	public static void reverseString_ArrayMethod(String value) {
		String text = value;
		String reverse = "";
		char []abc = text.toCharArray();
		for(int i=abc.length-1;i>=0;i--) {
			reverse = reverse+abc[i];
		}
		System.out.println(reverse);
	}
	
	public static void reverseString_StringBuffer(String value) {
		String text = value;
		StringBuffer sbf = new StringBuffer(text);
		StringBuffer reverse = sbf.reverse();
		System.out.println(reverse);
	}
	
	public static void reverseString_StringBuilder(String value) {
		String text = value;
		StringBuilder stb = new StringBuilder(text);
		StringBuilder reverse = stb.reverse();
		System.out.println(reverse);
	}
}
