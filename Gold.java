package Inheritance_18thDec;

import java.util.Scanner;

public class Gold extends Metal {

	public int price;
	public String GoldType;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getGoldType() {
		return GoldType;
	}

	public void setGoldType(String goldType) {
		GoldType = goldType;
	}
	
	public Gold() {
		super();
	}
	
	public Gold(int price, String goldType) {
		super();
		this.price = price;
		GoldType = goldType;
		setPrice(price);
		setGoldType(goldType);
	}

	public void setgoldData() {
		setData();
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter the price:");
	    setPrice(sc.nextInt());
	    System.out.println("Enter tye gold type :");
	    setGoldType(sc.next());
	}
	public void getgoldData() {
		getData();
		System.out.println("Gold price :"+getPrice());
		System.out.println("Gold type :"+getGoldType());
	}
	
}