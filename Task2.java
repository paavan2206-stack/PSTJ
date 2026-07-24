import java.util.Scanner;
import java.util.stream.IntStream;

public class Task2 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the index: ");
        int index = sc.nextInt();

        IntStream.range(0, arr.length)
                 .filter(i -> i == index)
                 .findFirst()
                 .ifPresentOrElse(
                     i -> System.out.println("Element at index " + i + " is: " + arr[i]),
                     () -> System.out.println("Invalid index!")
                 );

        sc.close();
    }
}