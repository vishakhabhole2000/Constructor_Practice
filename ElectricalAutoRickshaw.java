package Inheritance_21st_dec;

import java.util.Scanner;

public class ElectricalAutoRickshaw extends AutoRikshaw{

	public String eleAutoCompany;
	public int eleAutoPrice;
	
	public String getEleAutoCompany() {
		return eleAutoCompany;
	}
	public ElectricalAutoRickshaw() {
		super();
		this.eleAutoCompany = eleAutoCompany;
		this.eleAutoPrice = eleAutoPrice;
	}
	public void setEleAutoCompany(String eleAutoCompany) {
		this.eleAutoCompany = eleAutoCompany;
	}
	public int getEleAutoPrice() {
		return eleAutoPrice;
	}
	public void setEleAutoPrice(int eleAutoPrice) {
		this.eleAutoPrice = eleAutoPrice;
	}
	
	public void setEleAutoData() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the ele bike name = ");
		setEleAutoCompany(scanner.next());
		System.out.println("Enter the ele bike price = ");
		setEleAutoPrice(scanner.nextInt());
	}
	public void getEleAutoData() {
		System.out.println("Ele bike name "+getEleAutoCompany());
		System.out.println("ele bike price"+getEleAutoPrice() );
	}
	

}
