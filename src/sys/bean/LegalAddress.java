package sys.bean;

public class LegalAddress {
	
	private String street;
	private String civicNumber;
	private String postalCode;
	private String city;
	private String country;
	
	
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCivicNumber() {
		return civicNumber;
	}
	public void setCivicNumber(String civicNumber) {
		this.civicNumber = civicNumber;
	}
	public String getPostalCode() {
		return postalCode;
	}
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	
	public LegalAddress(String street, String civicNumber, String postalCode, String city, String country) {
		
		this.street = street;
		this.civicNumber = civicNumber;
		this.postalCode = postalCode;
		this.city = city;
		this.country = country;
	}
	
	@Override
	public String toString() {
		return "LegalAddress [street=" + street + ", civicNumber=" + civicNumber + ", postalCode=" + postalCode
				+ ", city=" + city + ", country=" + country + "]";
	}
	
	
	
	

}
