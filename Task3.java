import java.util.Arrays;
import java.util.Scanner;

public class Task3 {
	public static void main(String[] args) {
	int[] arr = {10,20,30,40,50,60,70,80,90};
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the element to search:");
	int key = sc.nextInt();
	int index = Arrays.binarySearch(arr,key);
	
	if( index>=0)
		System.out.println("Element found at index: " + index);
	else
		System.out.println("Element not found");
	
	sc.close();
}
}
