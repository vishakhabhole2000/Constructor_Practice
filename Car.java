package Inheritance_21st_dec;

import java.util.Scanner;

public class Car extends Vehicle {

	public Car(String vehicalType, String vehicalFuel, String carCompany, String carType) {
		super(vehicalType, vehicalFuel);
		setCarCompany(carCompany);
		setCarType(carType);
	}

	public Car() {
		super();

	}

	public String CarCompany;
	public String CarType;

	public String getCarCompany() {
		return CarCompany;
	}

	public void setCarCompany(String carCompany) {
		CarCompany = carCompany;
	}

	public String getCarType() {
		return CarType;
	}

	public void setCarType(String carType) {
		CarType = carType;
	}

	public void setCarData() {
		set_VehicalData();
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the car company = ");
		setCarCompany(scanner.next());
		System.out.println("Enter the car type = ");
		setCarType(scanner.next());
	}

	public void getCarData() {
		getVehicalData();
		System.out.println("Car company = " + getCarCompany());
		System.out.println("Car type = " + getCarType());
	}

}
