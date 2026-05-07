package Test;

import java.util.Scanner;

public class vowels {
	public static void main(String args[]) {
	 Scanner sc = new Scanner(System.in);

     System.out.print("enter a word:");
     String n = sc.nextLine();

     char arr[] = n.toCharArray();
     int count=0;
     int consonant=0;
     
     for(int i=0;i<=arr.length-1;i++) {
    	 
    	 char ch=n.charAt(i);
    	 
    	
    	 if( ch == 'a'||ch=='e'||ch=='i'||ch=='o'||ch=='u' &&  ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U' ) {
    		 
    		 count++;
    	 }
    	 else {
    		 consonant++;
    	 }
    	 
     }
     System.out.print("vowels="+ count + "consonant=" +consonant);
     
	}

     


}
