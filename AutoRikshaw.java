package Inheritance_21st_dec;

import java.util.Scanner;

public class AutoRikshaw extends Vehicle {

	public AutoRikshaw(String vehicalType, String vehicalFuel, String autoColour, int autoNumber) {
		super(vehicalType, vehicalFuel);
		setAutoColour(autoColour);
		setAutoNumber(autoNumber);
	}

	public AutoRikshaw() {
		super();

	}

	public String AutoColour;
	public int AutoNumber;

	public String getAutoColour() {
		return AutoColour;
	}

	public void setAutoColour(String autoColour) {
		AutoColour = autoColour;
	}

	public int getAutoNumber() {
		return AutoNumber;
	}

	public void setAutoNumber(int autoNumber) {
		AutoNumber = autoNumber;
	}

	public void setAutoData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Auto clr = ");
		setAutoColour(scanner.next());
		System.out.println("Enter the suto number = ");
	    setAutoNumber(scanner.nextInt());
	}
	public void getAutoData() {
		System.out.println("Auto colour = "+getAutoColour());
		System.out.println("Auto number = "+getAutoNumber());
	}
}
