package sys.business;

/*
 * Thread è una classe API che contiene
 * diversi metodi già utili a gestire
 * il ciclo di vita dei processi che
 * vogliano accedere ad una risorsa condivisa
 * in modalità concorrente
 */

/*
 * estendendo la classe Thread ereditiamo 
 * tutti i metodi di cui sopra e overridando il
 * metodo run dichiarato nell'ionterfaccia Runnable
 * padre di Trhead specifichiamo la logica della risorsa
 * condivisa
 */
public class Print extends Thread{
	
	/*
	 * synchronized è una keyword java che può essere
	 * usata per impostare un lock sulla risorsa condivisa
	 * in maniera tale che, pur non potendo controllare
	 * l'ordine dei Thread messi in esecuzione dal Thread
	 * Scheduler, abbiamo la garanzia che, qualsiasi Thread
	 * sia in running, termini in maniera atomatica l'esecuzuione
	 * del metodo run dopo aver iniziato
	 */
	@Override
	public synchronized void run() {
		
		
		for (int i=0; i<3; i++) {
			
			System.out.println(Thread.currentThread().getName() + " is printing");
			
			/*
			 * L'accesso al contenuto del metodo da parte dei vari Thread
			 * verrà gestito dal Thread Scheduler (processo nativo del SO)
			 * Il Thread Scheduler potrà decidere autonomamente quale Thread
			 * in ogni istante dovrà accedere al contenuto di questo metodo
			 * e potrà anche decidere se un Thread debba terminare l'esecuzione del run
			 * dopo aver iniziato o se debba essere messo in pausa (sleep) a favore dell'accesso
			 * pa parte di un altro Thread 
			 * 
			 * il metodo sleep può essere usato per impostare al Thread Scheduler uan durata
			 * massima di stato dormiente da parte di un thread
			 */
			
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
			
		}
		
		
	}
	
	

}
