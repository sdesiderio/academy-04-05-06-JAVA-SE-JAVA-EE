package sys;

public abstract class Azienda {
	
	public void fattura() {
		
		System.out.println("fattura con iva al 22%");
	}
	
	public  abstract void produce();
	
	
	public  abstract void assume();
	
	/*
	 * ha senso creare una classe astratta nel caso in cui uno o più metodi
	 * della classe figlia abbiano la medesima implementazione e uno o più metodi
	 * della classe figlia siano comuni ma abbiano necessità di implementazioni
	 * differenti
	 */
	
	

}
