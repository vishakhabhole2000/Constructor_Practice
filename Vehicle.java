package Inheritance_21st_dec;

import java.util.Scanner;

public class Vehicle {

	public String VehicalType;
	public String VehicalFuel;
	
	public Vehicle(String vehicalType, String vehicalFuel) {
		super();
		setVehicalType(vehicalType);
		setVehicalFuel(vehicalFuel);
	}

	public Vehicle() {
		super();
		
	}

	
	
	public String getVehicalType() {
		return VehicalType;
	}

	public void setVehicalType(String vehicalType) {
		VehicalType = vehicalType;
	}

	public String getVehicalFuel() {
		return VehicalFuel;
	}

	public void setVehicalFuel(String vehicalFuel) {
		VehicalFuel = vehicalFuel;
	}

	public void set_VehicalData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the vehical type:");
		setVehicalType(scanner.next());
		System.out.println("Enter the vehical fuel:");
		setVehicalFuel(scanner.next());
	}
	
	public void getVehicalData() {
		System.out.println("Vehical Type = "+getVehicalType());
		System.out.println("Vehical fuel = "+getVehicalFuel());
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
