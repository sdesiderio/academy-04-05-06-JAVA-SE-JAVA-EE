package sys;


@FunctionalInterface
public interface Sport {
	
	public void welcome();
	
	// metodo concreto (di classe)
	public static void soccerNews() {
		
		System.out.println("soccer news");
	}
	
	// metodo concreto (di istanza)
	public default void baseballNews() {
		
		
		System.out.println("baseball news");
	}
	
	
	

}
