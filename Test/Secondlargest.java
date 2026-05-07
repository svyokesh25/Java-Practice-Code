package Test;

import java.util.Scanner;

public class Secondlargest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

		System.out.print("enter size ");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.print("enter elements");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			
		}
		

        int max = arr[0];
        int second = arr[0];
        
        
        
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > second && arr[i] < max) {
                second = arr[i];
            }
        }

        System.out.println("Second largest: " + second);
    }
}


