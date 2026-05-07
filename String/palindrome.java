package String;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();

        char str[] = input.toCharArray();

       
        int startindex = 0;
        int endindex = str.length - 1;

        while (startindex <= endindex) {

            if (str[startindex] != str[endindex]) {
                break;
            }

            startindex++;
            endindex--;
        }

        if (startindex >= endindex) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}