package com.sistemi.informativi;

public class StudenteSemplice extends Studente{
	
	/*
	 * Override di un metodo
	 * la classe figlia riscrive un metodo della classe
	 * padre mantenendone intatta la firma ma cambiandone
	 * il corpo
	 */
	
	/*
	 * Una annotation è uno strumento sintattico rappresentato
	 * dal carattere speciale seguito da una keyword ed eventualemnte
	 * lista di parametri
	 * 
	 * In Java esistono due tipologie di annotation
	 * 
	 * 1. annotation di tipo commento (non viene interpretata in alcun modo dalla JVM)
	 * 2. annotation di tipo metadato (viene interpretata dalla JVM come una azione specifica da attuare a runtime)
	 */
	
    @Override
	public void studia() {
		
		System.out.println("studia e basta");
	}
	
	
	
}
