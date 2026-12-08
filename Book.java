package Practice;

import java.util.Scanner;

public class Book {
	String name;
	String Othour;
	private static int countObject = 0;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getOthour() {
		return Othour;
	}
	public void setOthour(String othour) {
		Othour = othour;
	}
	
	public void setDetails() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name = ");
		String name=sc.next();
		setName(name);
		System.out.println("Enter the Authour = ");
		String auhtour=sc.next();
		setOthour(auhtour);
	}
	public void getDetails() {
		System.out.println("Book Name :"+getName());
		System.out.println("Book Authour: "+getOthour());
	}
	public Book() {
		System.out.println("With Non-parametarized constructor: ");
		setDetails();
		getDetails();
		countObject++;
	}

	public Book(String name, String Othour) {
		System.out.println("With Parametarized constructor: ");
		this.name = name;
		this.Othour=Othour;
		getDetails();
		countObject++;
	}
	public static int getCountObject() {
        return countObject;
    }
}
