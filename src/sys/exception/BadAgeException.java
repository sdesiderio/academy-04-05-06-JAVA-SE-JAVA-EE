package sys.exception;

/*
 * estendendo Exception la classe BadeAgeException
 * vine inserita all'interno del dominio gerarchico
 * di ereditarietà delle Eccezioni API, per cui la
 * JVM a runtime sarà in grado di riconoscere all'interno
 * del dominio la presenza della nostra classe
 * 
 * poichè viene estesa Exception che, da specifiche Java SE,
 * rientra nella casistica di checked exceptions, anche BadAgeException
 * è una CHECKED Exception che andrà gestita applicativamente, ovvero
 * andrà chiesto esplicitamente alla JVM di "lanciarla" quando opportuno
 * tramute un costrutto idonero (try-catch, throw)
 */
public class BadAgeException extends Exception{
	
	
	public BadAgeException(String message) {
		
		/*
		 * utilizzando la keyword super richiamiamo
		 * il costruttore della classe padre Exception
		 * che già gestisce un messaggio di errore ma
		 * più generico rispetto al messaggio specifico
		 * che vogliamo dare alla nostra eccezione
		 * invocando il supercostruttore ereditiamo
		 * la logica intrinseca di rilevabilità dalla 
		 * JVM ma lo facciamo specificando un messaggio
		 * nostro di dettaglio dell'eccezione
		 */
		super(message);
	}

}
