package com.JavaProgram_19_02;

public class RemoveWhiteSpacesFromString {

	public static void removeWhiteSpecesFromString(String a) {
		String abc = a;
		System.out.println("Before removeing White Space:  "+abc);
		abc =abc.replaceAll("\\s","");
		System.out.println("After removing White Spaces:  "+abc);
	}
}
;