package Test;
import java.util.Scanner;

public class arraytarget {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("enter size ");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.print("enter elements");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			
		}
		
		
		System.out.print("enter target");
		int target=sc.nextInt();
		
		boolean a=false;
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==target) {
					System.out.print("The indices are"+ arr[i] +", "+ arr[j]);
					a=true;
					break;
				}
			}
		}
		
		if(!a) {
			System.out.print("Target not found");
		}
		
		
	}

}
