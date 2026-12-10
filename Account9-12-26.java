package practice;

import java.util.Scanner;

public class Account {
	String AccountNumber;
	double balance;

	public Account() {
		toAccept();
		toDisplay();
	}

	public Account(String AccountNumber, double balance) {
		this.AccountNumber = AccountNumber;
		this.balance = balance;
		toDisplay();
	}

	public void toAccept() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the AccountNumber:");
		this.AccountNumber = sc.next();

		System.out.println("Enter the balance:");
		this.balance = sc.nextDouble();

	}

	public void toDisplay() {
		System.out.println("AccountNumber : " + AccountNumber);
		System.out.println("balance:" + balance);
	}
}
