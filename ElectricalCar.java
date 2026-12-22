package Inheritance_21st_dec;

import java.util.Scanner;

public class ElectricalCar extends Car {

	public String electricCarcompany;
	public String electricCarprice;

	public ElectricalCar(String vehicalType, String vehicalFuel, String carCompany, String carType,
			String electricCarcompany, String electricCarprice) {
		super(vehicalType, vehicalFuel, carCompany, carType);
		setElectricCarcompany(electricCarcompany);
		setElectricCarprice(electricCarprice);
	}

	public ElectricalCar() {
		super();
	}

	public String getElectricCarcompany() {
		return electricCarcompany;
	}

	public void setElectricCarcompany(String electricCarcompany) {
		this.electricCarcompany = electricCarcompany;
	}

	public String getElectricCarprice() {
		return electricCarprice;
	}

	public void setElectricCarprice(String electricCarprice) {
		this.electricCarprice = electricCarprice;
	}

	public void setelectriccarData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the ele car company = ");
		setElectricCarcompany(scanner.next());
		System.out.println("Enter the ele car price = ");
        setElectricCarprice(scanner.next());
	}

	public void geteletriccarData() {
		System.out.println("Ele car company = "+getElectricCarcompany());
		System.out.println("Ele car price = "+getElectricCarprice());
	}
	
}
