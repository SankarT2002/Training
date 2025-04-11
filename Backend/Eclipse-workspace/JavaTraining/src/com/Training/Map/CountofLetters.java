package com.Training.Map;
import java.util.*;


public class CountofLetters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String word=sc.nextLine();
		
		char[] ch =word.toCharArray();
		
		
		Map<Character,Integer> m=new TreeMap<>();
		
		for (char c : ch) {
			if(m.containsKey(c)) {
				m.put(c,m.get(c)+1);
				System.out.println(m);
			}
			else {
				m.put(c, 1);
				System.out.println(m);
			}
		}
		
		
		System.out.println(m.entrySet());

	}

}
