package com.sistemi.informativi.main;

import com.sistemi.informativi.Person;

public class Main {

	public static void main(String[] args) {
		
		//1
		Person p1 = new Person();
		
		// 2
		p1.setFirstName("Mario");
		
		// 2
		p1.setLastName("Rossi");
		
		// 2
		p1.setAge(23);
		
		// 6
		System.out.println(p1.getFirstName() + " " +
		p1.getLastName() + " " +
		p1.getAge());
		
		
		

	}

}
