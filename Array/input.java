package Array;

import java.util.Scanner;

public class input {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Taking input
        System.out.print("Enter element: ");
        for(int i = 0; i < n; i++) {

            arr[i] = sc.nextInt();
        }

        // Printing array
        System.out.print("Array elements are:");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
