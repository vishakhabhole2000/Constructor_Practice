package Practice;
import Practice.Practice_ArrayQue1_11thDec;
public class EmployeeMain_11Dec_2026 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee_11Dec_2026 arr[] = new Employee_11Dec_2026[5];
		for (int i = 0; i < arr.length; i++) {
			arr[i]=new Employee_11Dec_2026();
			arr[i].toAccept();
		}
		
		Employee_11Dec_2026.sortAscendingArray(arr);
		System.out.println("Acending Array  = ");
		for (int i = 0; i < arr.length; i++) {
			arr[i].toShow();
			System.out.println();
		}
		
		Employee_11Dec_2026.sortAgeDescendingArray(arr);
		System.out.println("Acending Array  = ");
		for (int i = 0; i < arr.length; i++) {
			arr[i].toShow();
		
			System.out.println();
		}
		
	}

}
