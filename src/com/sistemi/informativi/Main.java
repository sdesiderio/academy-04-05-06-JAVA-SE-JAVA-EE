package com.sistemi.informativi;

public class Main {
	

	public static void main(String[] args) {
		
		
		/*
		 * Un oggetto Java si crea usando la keyword new
		 * e il costruttore di una Classe
		 * 
		 * Il costruttore di una classe è un metodo speciale
		 * che ha lo stesso nome della Classe e non ha alcun tipo
		 * di ritorno
		 * 
		 * ASSIOMA JAVA:
		 * ogni Classe ha un costruttore implicito (costruttore vuoto o di default)
		 * 
		 * p1 è una variabile che rappresenta una reference (riferimento) all'oggetto
		 * In Java la reference ad un Oggetto rappresenta un remote control sull'oggetto
		 * in rado di modificarne lo stato
		 * 
		 * Lo stato di un oggetto Java è il contenuto dell'oggetto, ovvero l'insieme
		 * dei valori delle sue variabili di istanza in un determinato istante temporale
		 */
		
		//1
		 Person p1 = new Person();
		 
		 //2
		 p1.firstName = "Mario";
		 
		 //3
		 p1.lastName = "Rossi";
		 
		 // 4
		 p1.age=23;
		 
		 // 5
		 System.out.println(p1.firstName + " " + p1.lastName + " " + p1.age);
		 
		 /*
		  * assegnando a null una reference si comunica al gc
		  * che l'oggetto che era da essa referenziato è
		  * "eligible for destruction" 
		  */
		 //p1=null;
		 
		

		 Person p2 = new Person();
		 p2.firstName="Marco";
		 p2.lastName="Verdi";
		 p2.age=34;
		 System.out.println(p2.firstName + " " + p2.lastName + " " +  p2.age);
		 
		//p2=null;
		 
		 /*
		  * p1 referenzia lo stesso oggetto
		  * referenziato da p2
		  */
		
		 
		 p1=p2;
		 
		 System.out.println(p1==p2);
		 
		 
		 
		
		
		

	}

}
