package sys.main;

import sys.business.AgeVerify;
import sys.exception.BadAgeException;
import sys.math.Operazione;

public class Main {

	public static void main(String[] args) throws BadAgeException {
		
		/*
		Operazione operazione = new Operazione();
		
		operazione.divisione(5, 0);
		
		*/
		
		
		AgeVerify ageVerify = new AgeVerify();
		ageVerify.verify(17);

	}

}
