package com.sistemi.informativi.main;

import com.sistemi.informativi.Person;

public class Main extends Object{

	public static void main(String[] args) {
		
		// 1
		Person p1 = new Person("Mario","Rossi",23);
		
		// 2
		System.out.println(p1.toString());
		
		
		Person p2 = new Person("Mario","Rossi",23);
		
		System.out.println(p1==p2);
		
		System.out.println(p1.equals(p2));

	}

}
