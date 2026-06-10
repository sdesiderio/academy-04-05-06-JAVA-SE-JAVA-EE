package sys.main;

import sys.Sport;

public class Main {

	public static void main(String[] args) {
		
		/*
		 * assegnazione ad una variabile di tipo interfaccia funzionale
		 * una intera funzione (anonima)
		 * 
		 * override di un metodo astratto dell'Interfaccia funzionale
		 * tramite il corpo di una funzione che abbiamo assegnato ad una
		 * variabile del tipo dell'interffacia funzionale 
		 * 
		 */
		Sport sport =  () -> System.out.println("welcome");
		
		
		sport.welcome();
		
		sport.baseballNews();
		
		Sport.soccerNews();
		
	
		
	}

}
