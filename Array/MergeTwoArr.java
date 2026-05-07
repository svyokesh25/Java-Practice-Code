package Array;

import java.util.Scanner;

public class MergeTwoArr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        //size of arr1
        System.out.print("Enter the size of Array1: ");
        int n1 = sc.nextInt();
        
        //values of arr1
        int arr1[] = new int[n1];
        System.out.println("Enter values of Array1:");
        for(int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
         
        
        //size of n2
        System.out.print("Enter the size of Array2: ");
        int n2 = sc.nextInt();
        
        
        //values of arr2
        int arr2[] = new int[n2];
        System.out.println("Enter values of Array2:");
        for(int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        
        int merge[] = new int[n1 + n2];

        // Merge arrays
        for(int i = 0; i < n1; i++) {
            merge[i] = arr1[i];
        }

        for(int i = 0; i < n2; i++) {
            merge[n1 + i] = arr2[i];
        }

        // Sort merged array (ascending)
        for(int i = 0; i < merge.length; i++) {
            for(int j = i + 1; j < merge.length; j++) {

                if(merge[i] > merge[j]) {
                    int temp = merge[i];
                    merge[i] = merge[j];
                    merge[j] = temp;
                }

            }
        }

        System.out.println("Result is:");
        for(int i = 0; i < merge.length; i++) {
            System.out.print(merge[i] + " ");
        }

        sc.close();
    }
}