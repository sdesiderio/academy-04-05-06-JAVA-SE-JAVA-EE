package sys.main;

import sys.business.Print;

public class Main {

	public static void main(String[] args) {
		
		Print print = new Print();
		
		/*
		 * passiamo in input print ai due
		 * Thread in quanto vogliamo che i Thread
		 * possano essere messi in esecuzione
		 * sulla risorsa condivisa rappresentata
		 * dal metodod run overridato nella classe
		 * Print
		 */
		
		
		// NEW --->>>oggetto vive nell'HEAP ma non nel Thread Pool
		Thread t1 = new Thread(print);
		
		// NEW --->>>oggetto vive nell'HEAP ma non nel Thread Pool
		Thread t2 = new Thread(print);
		
		
		t1.start(); // RUNNABLE (copia oggetto vive nel Thread Pool, da cui attinge il Thread Scheduler)
		t2.start(); // RUNNABLE (copia oggetto vive nel Thread Pool, da cui attinge il Thread Scheduler)
		
		
		

	}

}
