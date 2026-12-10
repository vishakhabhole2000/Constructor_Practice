package practice;

import practice.*;

public class MainBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Non-parametarized Constructor: ");
		Book object = new Book();
		System.out.println("Parametarized Constructor with Title and Author: ");
		Book objectConstructor2 = new Book("ABC", "Miss.ABC");
		System.out.println("Parametarized Constructor with Title and Author and price: ");
		Book objectConstructor3 = new Book("XYZ", "Miss.XYZ", 5000);

	}

}
