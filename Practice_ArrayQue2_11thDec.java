package Practice;
public class Practice_ArrayQue2_11thDec {

	public void secondSmallestElement(int arr[]) {
		int smallest = Integer.MAX_VALUE;
		int secoundsmallest = Integer.MAX_VALUE;
	
		for (int i : arr) {
			if(smallest > i) {
				secoundsmallest=smallest;
                smallest =i;
			}else if(secoundsmallest > i && i != smallest ) {
				secoundsmallest=i;
			}
		}
		System.out.println("SecoundSmallest element = "+secoundsmallest);
		
	}
	
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		int arr[] = {33,44,55,66,77,88};
		
		Practice_ArrayQue2_11thDec object = new Practice_ArrayQue2_11thDec();
		object.secondSmallestElement(arr);
		
	}
}
