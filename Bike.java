package Inheritance_21st_dec;

import java.util.Scanner;

public class Bike extends Vehicle {

	public String BikeCompany;
	public String BikeFuel;

	public Bike(String vehicalType, String vehicalFuel, String bikeCompany, String bikeFuel) {
		super(vehicalType, vehicalFuel);
		setBikeCompany(bikeCompany);
		setBikeFuel(bikeFuel);
	}

	public Bike() {
		super();
	}

	public String getBikeCompany() {
		return BikeCompany;
	}

	public void setBikeCompany(String bikeCompany) {
		BikeCompany = bikeCompany;
	}

	public String getBikeFuel() {
		return BikeFuel;
	}

	public void setBikeFuel(String bikeFuel) {
		BikeFuel = bikeFuel;
	}

	public void setBikeData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the bike company = ");
		setBikeCompany(scanner.next());
		System.out.println("Enter the bike fuel = ");
		setBikeFuel(scanner.next());
	}

	public void getBikeData() {
		System.out.println("Bike company = " + getBikeCompany());
		System.out.println("Bike fuel = " + getBikeFuel());
	}

}
