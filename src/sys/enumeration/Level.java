package sys.enumeration;

public enum Level {
	
	
	HIGH(1),
	MEDIUM(2),
	LOW(3);
	
	private int value;
	
  
	Level(int value){
		
		this.value = value;
	}
	
	public int getValue() {
		
		return value;
	}
	
	
	
	
	
	
	

}
