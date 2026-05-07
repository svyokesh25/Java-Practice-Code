package String;

import java.util.Scanner;

public class MaxChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        char arr[] = str.toCharArray();

        char maxChar = arr[0];
        int maxCount = 0;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                maxChar = arr[i];
            }
        }

        System.out.println("Max occurring: " + maxChar);
    }
}