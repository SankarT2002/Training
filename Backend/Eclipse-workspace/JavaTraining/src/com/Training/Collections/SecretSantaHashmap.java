package com.Training.Collections;
import java.util.*;

public class SecretSantaHashmap {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		HashMap <Integer,String> participants=new HashMap<>();
		
		participants.put(1,"Alice");
		participants.put(2,"Bob");
		participants.put(3,"Charlie");
		participants.put(4,"David");
		
		
		System.out.println(participants);
	}

}
