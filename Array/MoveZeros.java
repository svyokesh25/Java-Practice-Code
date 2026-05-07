package Array;

public class MoveZeros {
    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 3, 12};

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) {

                for(int j = i + 1; j < arr.length; j++) {
                    if(arr[j] != 0) {

                        // swap
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;

                        break;
                    }
                }
            }
        }

        // print result
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}