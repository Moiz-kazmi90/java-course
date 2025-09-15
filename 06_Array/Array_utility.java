import java.util.Scanner;

public class Array_utility {

    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO THE PROGRAM TO SUM AND AVERAGE");
        System.out.print("ENTER THE ELEMT NUMBER :- ");
        int size = input.nextInt();
        int[] arr = new int[size];
        int i = 0;
        while (i < size) {
            System.out.print("Enter THE ARRAY ELEMENT:- ");
            arr[i] = input.nextInt();
            i++;

        }
        return arr;
    }
}