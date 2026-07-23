import java.util.Scanner;

public class MissingNumb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // n is the maximum number (1 to n)
        int n = sc.nextInt();

        int[] arr = new int[n - 1];

        // Input array elements
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        // Sum of numbers from 1 to n
        int totalSum = n * (n + 1) / 2;

        // Sum of array elements
        int arraySum = 0;
        for (int i = 0; i < n - 1; i++) {
            arraySum += arr[i];
        }

        // Missing number
        int missingNumber = totalSum - arraySum;

        System.out.println("Missing Number = " + missingNumber);

        sc.close();
    }
}