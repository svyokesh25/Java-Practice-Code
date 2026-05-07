package Array;

public class Secondlarge {
    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 7};

        int max = arr[0];
        int second = arr[0];

        // Find largest
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        // Find second largest
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > second && arr[i] < max) {
                second = arr[i];
            }
        }

        System.out.println("Second largest: " + second);
    }
}
