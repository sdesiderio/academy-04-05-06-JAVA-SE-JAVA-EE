package sys.record;

public record LegalAddress(String street,String civicNumber,String postalCode,String city, String country) {

	
	/*
	 * Un record Java genera automaticamente una Classe con lo stesso nome del record che contiene:
	 * 
	 * variabili di istanza
	 * Custom Constructor (i cui parametri in input saranno quelli passati in input al record
	 * override metodo equals()
	 * override metodo hashCode()
	 * override del metodo toString()
	 * metodi di accesso alle variabili di istanza che hanno lo stesso nome delle varibili di istanza
	 * 
	 * NON GENERA I METODI DI SET!!!!!!!!
	 * 
	 * 
	 * 
	 */
	
	
}

