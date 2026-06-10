package sys.bean;

import java.util.List;

public class Company {
	
	private String vatNumber;
	
	// relazione HAS-A
	private LegalAddress legalAddress;
	
	// relazione HAS-A
	private List<Employee> employees;

	public String getVatNumber() {
		return vatNumber;
	}
	
	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}

	public LegalAddress getLegalAddress() {
		return legalAddress;
	}

	public void setLegalAddress(LegalAddress legalAddress) {
		this.legalAddress = legalAddress;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}


	public Company(String vatNumber, LegalAddress legalAddress, List<Employee> employees) {
		super();
		this.vatNumber = vatNumber;
		this.legalAddress = legalAddress;
		this.employees = employees;
	}

	@Override
	public String toString() {
		return "Company [vatNumber=" + vatNumber + ", legalAddress=" + legalAddress + ", employees=" + employees + "]";
	}
	
}
