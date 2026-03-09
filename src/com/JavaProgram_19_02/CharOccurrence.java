package com.JavaProgram_19_02;

public class CharOccurrence {

		
	public static void charOccurrences(String value) {
		//Char occurrences
		String a = value;		
		int l1 = a.length();
		int l2 = a.replace("a", "").length();
		int count = l1-l2;
		System.out.println("Number of Occurrene of given char is: "+count);
	}
	
	public static void charOccurrences2(String value) {
		String str = value;
		int count = 0;
				for (int i = 0; i < str.length(); i++) {
					if (str.charAt(i) == 'a') {
						count++;
					}
				}
				System.out.println("total count of a = " + count);  
	}

}
