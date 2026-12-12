package Practice;

public class Practice_ArrayQue1_11thDec {

	public void secondMaxElement(int arr[]) {
		int maxinum=0;
		int secoundMaxinum=0;
		for (int i : arr) {
			if(maxinum < i) {
			secoundMaxinum=maxinum;
			maxinum=i;
			}else if(secoundMaxinum < i) {
				secoundMaxinum=i;
			}
		}
		System.out.println("Secound maxinum element in an array = "+secoundMaxinum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[] = {22,33,44,55,66,77,88,99};
Practice_ArrayQue1_11thDec object = new Practice_ArrayQue1_11thDec();
object.secondMaxElement(arr);
	}

}
