package sys.main;

import sys.Operazione;

public class Main {

	public static void main(String[] args) {
		
		Operazione operazione = new Operazione();
		System.out.println(operazione.somma(3, 4));
		System.out.println(operazione.somma(2,6,12));
		System.out.println(operazione.somma(4.4f,9.9f));
		System.out.println(operazione.somma(8.2f,9.9f,7.5f));
		
		
	}

}
