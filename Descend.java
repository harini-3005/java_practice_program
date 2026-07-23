import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Descend {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Integer[] arr = new Integer[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Sort in descending order
        Arrays.sort(arr, Collections.reverseOrder());

        System.out.println("Array in descending order:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}