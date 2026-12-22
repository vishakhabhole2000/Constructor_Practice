package Inheritance_21st_dec;

import java.util.Scanner;

public class ElectricalBike extends Bike {

	public String eleBikename;
	public int eleBikeprice;

	public ElectricalBike(String vehicalType, String vehicalFuel, String bikeCompany, String bikeFuel,
			String eleBikename, int eleBikeprice) {
		super(vehicalType, vehicalFuel, bikeCompany, bikeFuel);
		setEleBikename(eleBikename);
		setEleBikeprice(eleBikeprice);
	}

	public ElectricalBike() {
		super();
	}

	public String getEleBikename() {
		return eleBikename;
	}

	public void setEleBikename(String eleBikename) {
		this.eleBikename = eleBikename;
	}

	public int getEleBikeprice() {
		return eleBikeprice;
	}

	public void setEleBikeprice(int eleBikeprice) {
		this.eleBikeprice = eleBikeprice;
	}

	public void setEleBikeData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the ele bike name = ");
		setEleBikename(scanner.next());
		System.out.println("Enter the ele bike price = ");
		setEleBikeprice(scanner.nextInt());
	}
	public void getEleBikeData() {
		System.out.println("Ele bike name "+getEleBikename());
		System.out.println("ele bike price"+getEleBikeprice() );
	}

}
