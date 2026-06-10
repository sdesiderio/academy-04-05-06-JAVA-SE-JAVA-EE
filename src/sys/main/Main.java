package sys.main;

import sys.Docente;
import sys.DocenteJava;
import sys.DocenteMicrosoft;

public class Main {

	public static void main(String[] args) {
	
		/*
		DocenteJava docenteJava = new DocenteJava();
		docenteJava.spiegaLinguaggio();
		docenteJava.spiegaFramework();
		docenteJava.spiegaArchitettura();
		
		DocenteMicrosoft docenteMicrosoft = new DocenteMicrosoft();
		docenteMicrosoft.spiegaLinguaggio();
		docenteMicrosoft.spiegaFramework();
		docenteMicrosoft.spiegaArchitettura();
		*/
		
		
		
	
		/*
		 * In Java è possibile avere oggetti e reference dello stesso tipo
		 * ma è possibile anche avere oggetti di tipo figlio e reference di 
		 * tipo padre-->>> in questo caso si parla di polimorfismo di oggetti
		 * 
		 * Polimorfismo di oggetti in Java: far assumere a runtime ad un oggetto 
		 * la forma di uno dei suoi figli, limitatamente ai metodi in comune
		 */
		
		
		
		Docente docenteJava = new DocenteJava();
		docenteJava.spiegaLinguaggio();
		docenteJava.spiegaFramework();
		docenteJava.spiegaArchitettura();
		
		DocenteJava docenteJava1 = new DocenteJava();
		docenteJava1.spiegaArchitettura();
	
		/*
		 *  Il Poliformismo Java applicato tra classi e interfacce
		 *  rappresenta l'implementazione LOOSE COUPLING
		 */
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
