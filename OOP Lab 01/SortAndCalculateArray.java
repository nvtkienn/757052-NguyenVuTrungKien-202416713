import java.util.Arrays;
import java.util.Scanner;

public class SortAndCalculateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] my_array1 = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            my_array1[i] = sc.nextInt();
        }
        Arrays.sort(my_array1);
        System.out.println("Sorted array: " + Arrays.toString(my_array1));
        int sum = 0;
        for (int num : my_array1) {
            sum += num;
        }
        double average = (double) sum / my_array1.length;
        System.out.println("Sum of elements in the array = " + sum);
        System.out.println("Average of elements in the array = " + average);
        sc.close();
    }
}
