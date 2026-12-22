package Inheritance_21st_dec;

import java.util.Scanner;

public class Truck extends Vehicle {

	public String truckColour;
	public int truckNumber;

	public String getTruckColour() {
		return truckColour;
	}

	public Truck(String vehicalType, String vehicalFuel, String truckColour, int truckNumber) {
		super(vehicalType, vehicalFuel);
		setTruckColour(truckColour);
		setTruckNumber(truckNumber);
	}

	public Truck() {
		super();

	}

	public void setTruckColour(String truckColour) {
		this.truckColour = truckColour;
	}

	public int getTruckNumber() {
		return truckNumber;
	}

	public void setTruckNumber(int truckNumber) {
		this.truckNumber = truckNumber;
	}

	public void setTruckData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the truck clr  = ");
		setTruckColour(scanner.next());
		System.out.println("Enter the truck number = ");
	    setTruckNumber(scanner.nextInt());
	
	}
	public void getTruckData() {
		System.out.println("Truck clr = "+getTruckColour());
		System.out.println("Truck number = "+getTruckNumber());
	}

}
