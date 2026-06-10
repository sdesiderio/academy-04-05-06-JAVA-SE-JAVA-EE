package sys.main;

import java.util.ArrayList;
import java.util.List;

import sys.bean.Company;
import sys.bean.Employee;
import sys.bean.LegalAddress;
import sys.enumeration.Level;

public class Main {
	

	public static void main(String[] args) {
		
		LegalAddress legalAddress = 
		new LegalAddress("Via dei mille","43/A","00100","Roma","Italia");
		Employee emp1 = new Employee("1028","Mario Rossi",Level.HIGH.getValue());
		Employee emp2 = new Employee("1029","Giada Russo",Level.MEDIUM.getValue());
		List<Employee> employees = new ArrayList<>();
		employees.add(emp1);
		employees.add(emp2);
		Company company = new Company("piva", legalAddress,employees);
		
		System.out.println(company.toString());
		
		
		

	}

}
