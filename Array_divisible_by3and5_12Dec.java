package Practice;

import java.util.Scanner;

public class Array_divisible_by3and5_12Dec {

	public void Array_Divisible() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the element = ");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Array ele divisble by 3 and 5  =");
		for (int i = 0; i < size; i++) {
			if (arr[i] % 3 == 0 && arr[i] % 5 == 0) {
				System.out.println(arr[i]);
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Array_divisible_by3and5_12Dec object = new Array_divisible_by3and5_12Dec();
		object.Array_Divisible();
	}

}
