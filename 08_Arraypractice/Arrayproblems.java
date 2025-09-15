// sum of array elemnt
// import java.util.Scanner;
/*
 * 
 * public class Arrayproblems {
 * public static void main(String[] args) {
 * int[] arr = { 10, 10, 10, 10, 10, 10, 10, 10, 10, 10 };
 * int sum = 0;
 * for (int i = 0; i < arr.length; i++) {
 * sum = sum + arr[i];
 * }
 * System.out.println(sum);
 * }
 * }
 */

// find max of array
/*
 * public class Arrayproblems {
 * public static void main(String[] args) {
 * int[] arr = { 10, 7, 8, 9, 12, 120, 500 };
 * int max = arr[0];
 * for (int i = 1; i < arr.length; i++) {
 * if (max < arr[i]) {
 * max = arr[i];
 * 
 * }
 * }
 * System.out.println(max);
 * }
 * }
 */
// find 2nd max of array
/*
 * public class Arrayproblems {
 * public static void main(String[] args) {
 * int[] arr = { 10, 7, 8, 9, 12, 120, 120 };
 * int max = Math.max(arr[0], arr[1]);
 * int smax = Math.min(arr[0], arr[1]);
 * for (int i = 2; i < arr.length; i++) {
 * if (arr[i] > max) {
 * smax = max;
 * max = arr[i];
 * } else if (arr[i] > smax && smax != max) {
 * smax = arr[i];
 * }
 * }
 * System.out.println(smax);
 * 
 * }
 * }
 */

//  reverse an array 

import java.util.Scanner;

public class Arrayproblems {
    public static void main(String[] args) {

        Scanner r = new Scanner(System.in);
        // System.out.println("enter the number how elemnts or array are formed ");
        int[] arr = new int[5];
        System.out.println("enter elements in array");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt();
        }
        System.out.println("Array in original order");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nreverse in array");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

    }

}
