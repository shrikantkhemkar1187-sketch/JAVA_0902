package com.JavaProgram_19_02;

public class RemoveSpecialCharFromString {

	public static void removeSpecialCharFromGivenString(String a) {
		String abc = a;
		System.out.println("Before removing special char:  "+abc);
		abc = abc.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println("After removing special char:  "+abc);
	}
}
