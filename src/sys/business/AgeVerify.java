package sys.business;

import sys.exception.BadAgeException;

public class AgeVerify {
	
	
	public void verify(int age) throws BadAgeException {
		
		if (age>=18) {
			
			System.out.println("correct age");
		}
		
		else {
			
			
			throw new BadAgeException("bad age exception");
		}
		
		
	}
	
	

}
