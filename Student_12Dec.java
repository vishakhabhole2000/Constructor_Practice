package Practice;

import java.util.Scanner;

public class Student_12Dec {

	int RollNo;
	String name;
	String address;
	String collegeName;

	public int getRollNo() {
		return RollNo;
	}

	public void setRollNo(int rollNo) {
		RollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public Student_12Dec() {
		
	}

	public Student_12Dec(int RollNo, String name, String address, String collegeName) {
		this.RollNo = RollNo;
		this.name = name;
		this.address = address;
		this.collegeName = collegeName;
		

	}

	public void toAccept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rollno:");
		int rollno = sc.nextInt();
		setRollNo(rollno);
		System.out.println("Enter the name:");
		String name = sc.next();
		setName(name);
		System.out.println("Enter the address:");
		String add = sc.next();
		setAddress(add);
		System.out.println("Enter the clgname:");
		String clgname = sc.next();
		setCollegeName(name);

	}

	public void toDisplay() {
		System.out.println("Student roll no: " + RollNo);
		System.out.println("Student name: " + name);
		System.out.println("Student address: " + address);
		System.out.println("Student clgname: " + collegeName);
	}

}
