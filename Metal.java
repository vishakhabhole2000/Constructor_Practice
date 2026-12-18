package Inheritance_18thDec;

import java.util.Scanner;

public class Metal {
	public String metalType;

	public int metalPrice;

	public Metal() {
		super();

	}

	public Metal(String metalType, int metalPrice) {
		super();
		setMetalType(metalType);
		setMetalPrice(metalPrice);
	}

	public String getMetalType() {
		return metalType;
	}

	public void setMetalType(String metalType) {
		this.metalType = metalType;
	}

	public int getMetalPrice() {
		return metalPrice;
	}

	public void setMetalPrice(int metalPrice) {
		this.metalPrice = metalPrice;
	}
	
	public void setData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the MetalType:");
		setMetalType(sc.nextLine());
		System.out.println("Enter the metal price : ");
		setMetalPrice(sc.nextInt());
	}

	public void getData() {
		System.out.println("Metal Tye :"+getMetalPrice());
		System.out.println("Metal price :"+getMetalType());
	}
	
	

}
