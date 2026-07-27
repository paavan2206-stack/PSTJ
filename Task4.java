import java.util.Arrays;
import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the no of elements: ");
		int n =sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter the array elements: ");
		for (int i = 0; i<n ; i++) {
			arr[i] = sc.nextInt();
		}

	Arrays.stream(arr)
		  .max()
		  .ifPresent(max -> System.out.println("Maxium element: "+max));
	
	sc.close();
	}

}
