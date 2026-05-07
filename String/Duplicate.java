package String;

import java.util.Scanner;

public class Duplicate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();

        char str[] = input.toCharArray();

        for (int i = 0; i < str.length; i++) {

            int flag = 0;

            for (int j = 0; j < str.length; j++) {
                if (str[i] == str[j]) {
                    flag++;
                }
            }

            if (flag == 1) {
                System.out.print(str[i]);
            }
        }
    }
}