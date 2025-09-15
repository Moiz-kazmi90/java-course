
import java.util.Arrays;

public class bubblesorting {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 1, 12, 3 };
        int n = arr.length;
        // outer loops
        for (int i = 0; i < n - 1; i++) {
            // inner loop
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}

// import java.util.Arrays;
// import java.util.Arrays;
/*
 * import java.util.Scanner;
 * 
 * public class bubblesorting {
 * public static void main(String[] args) {
 * Scanner input = new Scanner(System.in);
 * System.out.println("Enter the size of Array");
 * int size = input.nextInt();
 * int[] arr = new int[size];
 * for (int i = 0; i < size; i++) {
 * System.out.println("enter the array element");
 * arr[i] = input.nextInt();
 * }
 * System.out.print("Original Array:[ ");
 * for (int i = 0; i < arr.length; i++) {
 * System.out.print(arr[i] + " ");
 * if (i < arr.length - 1) {
 * System.out.print(",");
 * 
 * }
 * }
 * System.out.println("]");
 * // call method
 * int[] sortedArray = bubblesort(arr);
 * System.out.print("sorted array:[ ");
 * 
 * for (int i = 0; i < sortedArray.length; i++) {
 * System.out.print(arr[i] + " ");
 * if (i < arr.length - 1) {
 * System.out.print(",");
 * 
 * }
 * 
 * }
 * System.out.println("]");
 * 
 * }
 * 
 * static int[] bubblesort(int[] arr) {
 * int n = arr.length;
 * for (int k = 0; k < n - 1; k++) {
 * for (int j = 0; j < n - 1 - k; j++) {
 * if (arr[j] > arr[j + 1]) {
 * int temp = arr[j];
 * arr[j] = arr[j + 1];
 * arr[j + 1] = temp;
 * }
 * }
 * }
 * return arr;
 * }
 * }
 */