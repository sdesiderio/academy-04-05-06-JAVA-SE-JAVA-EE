package sys.main;

import sys.Azienda;
import sys.AziendaInformatica;
import sys.AziendaMeccanica;

public class Main {

	public static void main(String[] args) {
		
		
	AziendaMeccanica aziendaMeccanica = new AziendaMeccanica();
	aziendaMeccanica.fattura();
	aziendaMeccanica.produce();
	aziendaMeccanica.assume();
	
	AziendaInformatica aziendaInformatica = new AziendaInformatica();
	aziendaInformatica.fattura();
	aziendaInformatica.produce();
	aziendaInformatica.assume();
	
	
		
		

	}

}
