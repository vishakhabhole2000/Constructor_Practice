package practice;

import java.util.Scanner;

public class Book {

	String title;
	String author;
	Double price;
	
	public Book(){
		toAccept();
		toDisplay();
	}
	public Book(String title,String author) {
		this.title=title;
		this.author=author;
		toDisplay();
	}
	public Book(String title, String author , double price ) {
		this.title=title;
		this.author=author;
		this.price=price;
		toDisplay();
	}
	
	public void toAccept() {
		Scanner sc = new Scanner(System.in);

	    System.out.println("Enter the title:");
	    this.title = sc.next();

	    System.out.println("Enter the author:");
	    this.author = sc.next();

	    System.out.println("Enter the price:");
	    this.price = sc.nextDouble();
	     
	     
	}
	
	public  void toDisplay() {
		System.out.println("Title : "+title);
		System.out.println("Author: "+author);
		System.out.println("Price : "+price);
	}
	
	


}
