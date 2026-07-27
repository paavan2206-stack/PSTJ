import java.util.Arrays;
import java.util.Scanner;

public class Task5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the no of elements: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the array elements: ");
		for (int i = 0; i < n; i++) {
			arr[i] =  sc.nextInt();
		}
		System.out.print("Enter the value of K: ");
		int k = sc.nextInt();
		
		if (k > 0 && k <= n) {
			Arrays.stream(arr)
				  .sorted()
				  .skip(k - 1)
				  .findFirst()
				  .ifPresent(num -> System.out.println("The "+k+"th smallest element is: "+num));
		}else {
			System.out.println("Invalid value of K.");
		}
		
		sc.close();
	}

}
