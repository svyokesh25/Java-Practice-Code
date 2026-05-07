package Array;

public class Arraysorted {
    public static void main(String[] args) {

        int[] arr = {5, 3, 7, 1, 4};

        boolean isSorted = true;

        // Check if sorted
        for(int i = 0; i < arr.length - 1; i++) {
            if(arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        }

        // If not sorted → sort using i, j=i+1
        if(isSorted==false) {

            for(int i = 0; i < arr.length - 1; i++) {
                for(int j = i + 1; j < arr.length; j++) {

                    if(arr[i] > arr[j]) {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }

            System.out.println("Array was not sorted, now sorted:");
        } else {
            System.out.println("Array is already sorted:");
        }

        // Print array
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}