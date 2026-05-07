package Array;

public class Duplicate {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 5, 1, 1};

        for (int i = 0; i < arr.length; i++) {

            int count = 0;
            
            
            // check if already printed
            boolean printed = false;
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    printed = true;
                    break;
                }
            }
            
            if(printed==true) {
            	continue;
            }

            //check duplicate
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

        

            if (count > 1) {
                System.out.println(arr[i] + " occurs " + count + " times");
            }
        }
    }
}
