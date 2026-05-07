package operators;
import java.util.Scanner;
public class AddWithoutOperator {
	public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        while(b!=0) {
        	int c=a&b;
        	a=a^b;
        	b=c<<1;
        }
        System.out.print("Addition = "+a);
        sc.close();
        
	}

}
