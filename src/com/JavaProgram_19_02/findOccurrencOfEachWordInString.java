package com.JavaProgram_19_02;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class findOccurrencOfEachWordInString {

	public static void findOccurrenceOfWordInString(String a) {
		String abc = a;
		String pqr[] = abc.split(" ");
		Map<String, Integer> map = new HashMap<>();
		for (String word : pqr) {
			if (map.containsKey(word)) {
				map.put(word, map.get(word) + 1);
			} else {
				map.put(word, 1);
			}
		}

		Set<String> set = map.keySet();
		for (String word : set) {
			if (map.get(word) > 1) {
				System.out.println(word + " :: " + map.get(word));
			}
		}
	}

	// find occurrence of char in String
	public static void findOccurrenceOfCharFromString(String a)
	{
		String abc =a;
		char pqr[] = abc.toCharArray();
		Map<Character, Integer> map = new HashMap<>();
		for(char c:pqr)
		{
			if(map.containsKey(c)) {					
			map.put(c, map.get(c)+1);
		}else
		{
			map.put(c, 1);
		}
			
		Set<Character> set = map.keySet();
		for(char C:set)
		{
			if(map.get(C)>1)
			{
				System.out.println(C+"  ::  "+map.get(C));
			}
		}
	}
}
	
}
