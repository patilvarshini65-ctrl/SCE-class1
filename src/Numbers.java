import java.util.Scanner;

public class Numbers {
    public static void swap(int arr) {
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1]= temp;
    }
        public static void main(String[] args) {
            int arr[] = {10,20};
            swap(arr);
            System.out.print(arr[0]);
            System.out.print(arr[1]);
            System.out.println("Before swapping:");
            int[] result = swap(arr[0],arr[1]);
            System.out.println("After swapping:");
            System.out.println("First number = " + result[0]);
            System.out.println("Second number = " + result[1]);
        }

    }
}
