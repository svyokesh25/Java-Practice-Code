package Test;

import java.util.Scanner;

public class Reverse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        char arr[] = str.toCharArray();

        for (int i = arr.length - 1; i >= 0; i--) {
        	for (int j = arr.length - 1; j >= 0; j--) {
            System.out.print(arr[j]);
            
           
            
        }
        	return;	
        	
        }
      
        
        
        
    }
}
