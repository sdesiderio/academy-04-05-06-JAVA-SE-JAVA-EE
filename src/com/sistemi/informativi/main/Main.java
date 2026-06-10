package com.sistemi.informativi.main;

import com.sistemi.informativi.Persona;
import com.sistemi.informativi.Studente;
import com.sistemi.informativi.StudenteLavoratore;
import com.sistemi.informativi.StudenteSemplice;

public class Main {

	public static void main(String[] args) {
		
		Persona persona = new Persona();
		persona.mangia();
		persona.cammina();
		persona.dorme();
		
		
		
		Studente studente = new Studente();
		studente.mangia();
		studente.cammina();
		studente.dorme();
		// studia
		studente.studia();
		
		StudenteSemplice studenteSemplice = new StudenteSemplice();
		studenteSemplice.mangia();
		studenteSemplice.dorme();
		studenteSemplice.cammina();
		// studia e basta
		studenteSemplice.studia();
		
		StudenteLavoratore studenteLavoratore = new StudenteLavoratore();
		studenteLavoratore.mangia();
		studenteLavoratore.dorme();
		studenteLavoratore.cammina();
		// studia e lavora
		studenteLavoratore.studia();
		
		
		
		
		
		

	}

}
