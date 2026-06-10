package sys.bean;

public class Company {
	
	private String vatNumber;
	private String businessName;
	private String legalAddress;
	
	public String getVatNumber() {
		return vatNumber;
	}
	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}
	public String getBusinessName() {
		return businessName;
	}
	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}
	public String getLegalAddress() {
		return legalAddress;
	}
	public void setLegalAddress(String legalAddress) {
		this.legalAddress = legalAddress;
	}
	
	public Company(String vatNumber, String businessName, String legalAddress) {
		
		this.vatNumber = vatNumber;
		this.businessName = businessName;
		this.legalAddress = legalAddress;
	}
	
	@Override
	public String toString() {
		return "Company [vatNumber=" + vatNumber + ", businessName=" + businessName + ", legalAddress=" + legalAddress
				+ "]";
	}
	
	
	
	

}
