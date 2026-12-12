package Practice;

import java.util.Scanner;

public class Employee_11Dec_2026 {

	int Employee_id;
	String Employee_name;
	String Employee_email;
	int Salary;
	int age;
	public int getSalary() {
		return Salary;
	}

	public void setSalary(int salary) {
		Salary = salary;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	
	public int getEmployee_id() {
		return Employee_id;
	}

	public void setEmployee_id(int employee_id) {
		Employee_id = employee_id;
	}

	public String getEmployee_name() {
		return Employee_name;
	}

	public void setEmployee_name(String employee_name) {
		Employee_name = employee_name;
	}

	public String getEmployee_email() {
		return Employee_email;
	}

	public void setEmployee_email(String employee_email) {
		Employee_email = employee_email;
	}

	public static  void sortAscendingArray(Employee_11Dec_2026 arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if(arr[i].getSalary() > arr[j].getSalary()) {
					Employee_11Dec_2026 temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
	}
	
	public static void sortAgeDescendingArray(Employee_11Dec_2026 arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].getAge() < arr[j].getAge()) {
					Employee_11Dec_2026 temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	
	public  Employee_11Dec_2026() {
		
	}
	public  Employee_11Dec_2026(int Employee_id , String Employee_name , String Employee_email) {
		this.Employee_id=Employee_id;
		this.Employee_name=Employee_name;
		this.Employee_email=Employee_email;
		
	}
	public void toAccept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Emp_id = ");
		int empid=sc.nextInt();
		setEmployee_id(empid);
		System.out.println("Enter the Employee_name = ");
		String empname=sc.next();
		setEmployee_name(empname);
		System.out.println("Enter the Employee_email = ");
		String empemail=sc.next();
		setEmployee_email(empemail);
		System.out.println("Enter the Employee_salary = ");
		int empsalary=sc.nextInt();
		setSalary(empsalary);
		System.out.println("Enter the Employee_age= ");
		int empage=sc.nextInt();
		setAge(empage);
	}
	public void toShow() {
		System.out.println("Emp id = "+this.Employee_id);
		System.out.println("Emp name = "+this.Employee_name);
		System.out.println("Emp email = "+this.Employee_email);
		System.out.println("Emp salary = "+this.Salary);
		System.out.println("Emp salary = "+this.age);
		
	}
	
	
}
