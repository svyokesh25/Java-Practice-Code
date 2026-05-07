
package BasicPrograms;
import java.util.Scanner;


 
public class Factorial {
	public static void main(String args[]) {
		Scanner F=new Scanner(System.in);
		System.out.println("Enter No:");
		int n=F.nextInt();
		int fact=1;
		int i;
		for(i=1;i<=n;i++) {
			fact=fact*i;
		}
		System.out.println("factorial of " + n +"=" +fact );
		F.close();
		}
	
	

}
