package Practice;

import java.util.Scanner;

public class Car {
	Double price;
	String company_name;
	String model;
	String type;
	private static int countObject = 0;
	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getCompany_name() {
		return company_name;
	}

	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void toAccept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Price");
		double price = sc.nextDouble();
		setPrice(price);
		System.out.println("Enter the Company name");
		String company_name = sc.next();
		setCompany_name(company_name);
		System.out.println("Enter the model");
		String model = sc.next();
		setModel(model);
		System.out.println("Enter the type");
		String type = sc.next();
		setType(type);
	}

	public void toShow() {
		System.out.println("Price:" + getPrice());
		System.out.println("Company name :" + getCompany_name());
		System.out.println("Model: " + getModel());
		System.out.println("Type :" + getType());
	}

	public Car() {
		System.out.println("With Non-parametarized constructor: ");
		toAccept();
		toShow();
		countObject++;
		
	}

	public Car(double price, String name, String model, String type) {
		System.out.println("With Parametarized constructor: ");
		this.price = price;
		this.company_name = name;
		this.model = model;
		this.type = type;
		toShow();
		countObject++;
	}
	public static int getCountObject() {
        return countObject;
    }
}
