package Practice_23rd_Dec;

import java.util.Scanner;

public class Employee_23rdDec {

	public int employeeNumber;
	public String employeeName;
	
	public Employee_23rdDec(int employeeNumber, String employeeName) {
		super();
		setEmployeeNumber(employeeNumber);
		setEmployeeName(employeeName);
	}
	public Employee_23rdDec() {
		super();
	}
	
	
	public int getEmployeeNumber() {
		return employeeNumber;
	}
	public void setEmployeeNumber(int employeeNumber) {
		this.employeeNumber = employeeNumber;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	
	public void setEmployeeData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Emp no = ");
		setEmployeeNumber(sc.nextInt());
		System.out.println("Enter the emp name = ");
		setEmployeeName(sc.next());
	}

	public void getEmployeeData() {
		System.out.println("Emp no = "+getEmployeeNumber());
		System.out.println("Emp name = "+getEmployeeName());
	}
}























