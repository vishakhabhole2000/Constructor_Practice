package Practice_23rd_Dec;

import java.util.Scanner;

public class Phone_23rd_dec extends Employee_23rdDec {
	public int phoneNumber;
	public String phoneCompany;
	
	public Phone_23rd_dec(int employeeNumber, String employeeName, int phoneNumber, String phoneCompany) {
		super(employeeNumber, employeeName);
		setPhoneNumber(phoneNumber);
		setPhoneCompany(phoneCompany);
	}
	

	public int getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getPhoneCompany() {
		return phoneCompany;
	}

	public void setPhoneCompany(String phoneCompany) {
		this.phoneCompany = phoneCompany;
	}

	

	public Phone_23rd_dec() {
		super();
	}

	public void setPhoneData() {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the phone number = ");
		setPhoneNumber(scanner.nextInt());
		System.out.println("Enter the phone company = ");
		setPhoneCompany(scanner.next());
	}
	public void getPhoneData() {
	
		System.out.println("Phone number = "+getPhoneNumber());
		System.out.println("Phone company = "+getPhoneCompany());
	}
}
