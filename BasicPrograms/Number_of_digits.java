package BasicPrograms;
import java.util.Scanner;

public class Number_of_digits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no");
		int num=sc.nextInt();
		
		int count=0;
		for(;num!=0;num=num/10) {
			count++;
		}
		System.out.println("Count of Digits= " +count);
		sc.close();
		

	}

}
